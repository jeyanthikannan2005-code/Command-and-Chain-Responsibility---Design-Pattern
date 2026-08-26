public abstract class LoanApprover {

    protected LoanApprover next;

    public void setNext(LoanApprover next) {
        this.next = next;
    }

    public abstract void approve(LoanRequest request);
}