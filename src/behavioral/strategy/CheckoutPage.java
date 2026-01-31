package behavioral.strategy;

public class CheckoutPage {

    public void pay(PayMethod payMethod) {
        payMethod.pay();
    }
}
