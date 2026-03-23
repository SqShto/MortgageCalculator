public class LoanService {

    public LoanService() {

    }

    public double monthlyPayment(double principal, double annualFee, int months) {
        double monthlyFee = annualFee / 12;
        double monnthlyPayment = 0;
        if (monthlyFee > 0) {
            monnthlyPayment = (principal * monthlyFee * Math.pow(1 + monthlyFee, months)) / (Math.pow(1 + monthlyFee, months) - 1);
        } else monnthlyPayment = principal / months;
        return monnthlyPayment;
    }

    public double monthlyPropertyTax(double annualPropertyTax) {
        return annualPropertyTax / 12;
    }


    public void LoanSummary(Loan loan) {
        UserInterface interf = new UserInterface();
        double totalMonthly = monthlyPayment(loan.getPrincipal(), loan.getAnnualFee(), loan.getTimePeriod());
        double remaining = loan.getPrincipal();
        double interest = remaining * loan.getAnnualFee() / 12;
        double principal = totalMonthly - interest;
        double monthlyTax = monthlyPropertyTax(loan.getAnnualPropertyTax());
        if (loan.getAnnualPropertyTax() > 0) {
            interf.printTable(loan, principal,interest,totalMonthly,remaining,monthlyTax);
        }else {
            interf.printTable(loan, principal,interest,totalMonthly,remaining);
        }
    }
}
