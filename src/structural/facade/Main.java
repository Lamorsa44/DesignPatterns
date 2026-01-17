package structural.facade;

public class Main {
    static void main() {
        String text = "Wow Java 25 Encryption";
        FacadeEncoder facadeEncoder = FacadeEncoder.getInstance();

        var encoded = facadeEncoder.encode(text);
        System.out.println(encoded);
        String decoded = facadeEncoder.decode(encoded);
        System.out.println(decoded);
    }
}
