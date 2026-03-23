void main() {
   UserInterface userInterface = new UserInterface();
    LoanService service = new LoanService();
    Loan loan = userInterface.askLoanDetails();
    service.LoanSummary(loan);
}
