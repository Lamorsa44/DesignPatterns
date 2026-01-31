package behavioral.chain;

public class EuroATM extends ATM {

    public EuroATM(ATM next) {
        super(next);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        switch (request.getCurrency()) {
            case EUR -> System.out.println("Dispensing €" + request.getAmount());
            case null -> {}
            default -> next.dispense(request);
        }
    }
}
