package behavioral.chain;

public class UsDollarATM extends ATM {

    public UsDollarATM(ATM next) {
        super(next);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        switch (request.getCurrency()) {
            case USD -> System.out.println("Dispensing $" + request.getAmount());
            case null -> {}
            default -> next.dispense(request);
        }
    }
}
