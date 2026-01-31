package behavioral.chain;

public abstract class ATM {
    protected final ATM next;

    public ATM(ATM next) {
        this.next = next;
    }

    public abstract void dispense(WithdrawalRequest request);
}
