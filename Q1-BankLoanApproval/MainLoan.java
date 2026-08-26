public class MainLoan {

    public static void main(String[] args) {

        LoanApprover officer = new LoanOfficer();
        LoanApprover branch = new BranchManager();
        LoanApprover regional = new RegionalManager();

        officer.setNext(branch);
        branch.setNext(regional);

        LoanRequest request =
                new LoanRequest("Jeyanthi", 300000);

        officer.approve(request);
    }
}