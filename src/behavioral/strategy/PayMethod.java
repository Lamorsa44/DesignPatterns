package behavioral.strategy;

public interface PayMethod {
    void pay();

    PayMethod CREDIT_CARD = () -> System.out.println("Payment made with card");
    PayMethod BANK_TRANSFER = () -> System.out.println("Payment made by bank transfer");
}
