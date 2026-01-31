package behavioral.chain;

public class App {

    static void main(String[] args) {
        var request = new WithdrawalRequest(20, WithdrawalRequest.Currency.EUR);
        var atm = createChain();
        atm.dispense(request);
    }

    private static ATM createChain() {
        return new UsDollarATM(new EuroATM(null));
    }

}
