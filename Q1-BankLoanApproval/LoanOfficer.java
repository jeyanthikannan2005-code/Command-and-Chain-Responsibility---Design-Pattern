public class LoanOfficer extends LoanApprover {

    @Override
    public void approve(LoanRequest request) {

        if (request.loanAmount <= 50000) {

            System.out.println("Loan Approved");
            System.out.println();
            System.out.println("Customer Name : " + request.customerName);
            System.out.println("Approved By   : Loan Officer");
            System.out.println("Loan Amount   : " + request.loanAmount);
            System.out.println("Approval Status : Approved");

        } else {

            next.approve(request);
        }
    }
}