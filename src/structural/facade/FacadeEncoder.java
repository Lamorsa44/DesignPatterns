package structural.facade;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;

public class FacadeEncoder {
    private static final FacadeEncoder instance = new FacadeEncoder();
    private final Cipher cipher;
    private final KEM.Encapsulator encapsulator;
    private final KEM.Decapsulator decapsulator;
    private final GCMParameterSpec gcmSpec;

    private FacadeEncoder() {}

    {
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            KEM kem = KEM.getInstance("ML-KEM");
            KeyPairGenerator pairGenerator = KeyPairGenerator.getInstance("ML-KEM");
            KeyPair keyPair = pairGenerator.generateKeyPair();
            encapsulator = kem.newEncapsulator(keyPair.getPublic());
            decapsulator = kem.newDecapsulator(keyPair.getPrivate());
            byte[] iv = new byte[12];
            SecureRandom.getInstanceStrong().nextBytes(iv);
            gcmSpec = new GCMParameterSpec(128, iv);
        } catch (NoSuchAlgorithmException | InvalidKeyException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized FacadeEncoder getInstance() {
        return instance;
    }

    public EncryptedData encode(String message) {
        try {
            KEM.Encapsulated encapsulate = encapsulator.encapsulate();
            SecretKey secretKey = new SecretKeySpec(encapsulate.key().getEncoded(), "AES");
            synchronized (cipher) {
                cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);
                return new EncryptedData(encapsulate.encapsulation(), cipher.doFinal(message.getBytes()));
            }
        } catch (InvalidKeyException | InvalidAlgorithmParameterException |
                 IllegalBlockSizeException | BadPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    public String decode(EncryptedData encoded) {
        try {
            SecretKey secretKey = new SecretKeySpec(decapsulator.decapsulate(encoded.encapsulation()).getEncoded(), "AES");
            synchronized (cipher) {
                cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);
                return new String(cipher.doFinal(encoded.ciphertext()));
            }
        } catch (DecapsulateException | InvalidKeyException | InvalidAlgorithmParameterException |
                 IllegalBlockSizeException | BadPaddingException e) {
            throw new RuntimeException(e);
        }
    }
}
