package behavioral.strategy;

public class App {

    public static void main(String[] args) {

        var checkoutPage = new CheckoutPage();

        checkoutPage.pay(PayMethod.CREDIT_CARD);
        checkoutPage.pay(PayMethod.BANK_TRANSFER);
    }
}
