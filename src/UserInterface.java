import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterface {
    Scanner scanner = new Scanner(System.in);

    public UserInterface() {
    }

    public Loan askLoanDetails() {
        Loan loan = new Loan();
        System.out.println("Hello, please input your loan details:");
        loan.setPriceOfProperty(askForMoneyInput("Price of property:"));
        do {
            double downP = askForMoneyInput("Down payment:");
            if (downP <= loan.getPriceOfProperty()) {
                loan.setDownPayment(downP);
                break;
            } else {
                System.out.println("Down payment cannot be more than the price.");
            }
        } while (true);
        loan.setAnnualFee(askForFee("Annual fee in %:"));
        loan.setTimePeriod(askForTimePeriod());
        loan.setAnnualPropertyTax(askForPropertyTax());
        return loan;
    }

    private double askForMoneyInput(String message) {
        System.out.println(message);
        double moneyInput = getDoubleInput();
        if (moneyInput < 0) {
            System.out.println("Invalid input, number must be higher than 0");
            return askForMoneyInput(message);
        }
        return moneyInput;
    }

    private double askForFee(String message) {
        System.out.println(message);
        double fee = getDoubleInput();
        if (fee < 0 || fee > 100) {
            System.out.println("Invalid input, number must be between 0 and 100");
            return askForFee(message);
        }
        return fee / 100;
    }

    private int askForTimePeriod() {
        System.out.println("Time Period:");
        int timeP = getIntInput();
        if (timeP < 1 || timeP > 40) {
            System.out.println("Invalid input, number must be between 1-40");
            return askForTimePeriod();
        }
        return timeP * 12;
    }

    private double askForPropertyTax() {
        System.out.println("Do you wish to enter annual property tax. y/n");
        String input = getStringInput();
        if (input.equals("y")) {
            return askForMoneyInput("Please input your tax:");
        } else if (input.equals("n")) {
            return 0;
        } else askForPropertyTax();
        return 0;
    }

    private int getIntInput() {
        do{
            try{
                return scanner.nextInt();
            }catch(InputMismatchException E){
                System.out.println("Please enter a proper value.");
                scanner.next();
            }
        }while (true);
    }

    private double getDoubleInput() {
        do{
            try{
                return scanner.nextDouble();
            }catch(InputMismatchException E){
                System.out.println("Please enter a proper value.");
                scanner.next();
            }
        }while (true);
    }

    private String getStringInput() {
        do{
            try{
                return scanner.next();
            }catch(InputMismatchException E){
                System.out.println("Please enter a proper value.");
                scanner.next();
            }
        }while (true);
    }

    private int findColumnLength(double field){
        String findLength = "" + field;
        return findLength.length()+1;
    }

    public void printTable(Loan loan, double principal, double interest, double totalMonthly, double remaining, double monthlyTax) {
        int count = 1;
        LocalDate date = loan.getStartingDate();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        String formattedDate = loan.getStartingDate().format(formatter);
        System.out.println("Summary:" + "\n");
        System.out.printf("Monthly P&I = %.2f", principal);
        System.out.printf(" & %.2f", interest);
        System.out.printf("; Monthly Tax = %.2f", monthlyTax);
        System.out.printf("; Total monthly = %.2f", totalMonthly + monthlyTax);
        System.out.printf("; Total interest = %.2f", loan.getAnnualFee());
        System.out.print("; Payoff Date = " + loan.getStartingDate() + "\n");
        System.out.println("\n" + "#  | Date    | Principal | Interest | (Tax) | Total    | Balance");
        do {
            System.out.println();
            System.out.printf("%-3d| ", count);
            System.out.print(formattedDate + " | ");
            System.out.printf("%-9.2f | ", principal);
            System.out.printf("%-8.2f | ", interest);
            System.out.printf("%-4.2f | ", monthlyTax);
            System.out.printf("%-8.2f | ", totalMonthly + monthlyTax);
            System.out.printf("%-8.2f  ", remaining);
            count++;
            remaining = remaining - principal - monthlyTax;
            date = date.plusMonths(1);
            formattedDate = date.format(formatter);
            if (count % 120 == 0) {
                System.out.println("\n" + "120 entries printed, do you wish to continue? [y/n]");
                if (getStringInput().equals("n")) {
                    break;
                }
            }
        } while (remaining != 0);
    }

    public void printTable(Loan loan, double principal, double interest, double totalMonthly, double remaining) {
        int count = 1;
        LocalDate date = loan.getStartingDate();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        String formattedDate = date.format(formatter);
        System.out.println("Summary:" + "\n");
        System.out.printf("Monthly P&I = %.2f", principal);
        System.out.printf(" & %.2f", interest);
        System.out.printf("; Total monthly = %.2f", totalMonthly);
        System.out.printf("; Total interest = %.2f", loan.getAnnualFee());
        System.out.print("; Payoff Date = " + loan.getStartingDate() + "\n");
        System.out.println("\n" + "#  | Date    | Principal | Interest | Total    | Balance");
        do {
            System.out.println();
            System.out.printf("%-3d| ", count);
            System.out.print(formattedDate + " | ");
            System.out.printf("%-9.2f | ", principal);
            System.out.printf("%-8.2f | ", interest);
            System.out.printf("%-8.2f | ", totalMonthly);
            System.out.printf("%-8.2f  ", remaining);

            count++;
            remaining = remaining - principal;
            date = date.plusMonths(1);
            formattedDate = date.format(formatter);
            if (count % 120 == 0) {
                System.out.println("\n" + "120 entries printed, do you wish to continue? [y/n]");
                if (getStringInput().equals("n")) {
                    break;
                }
            }
        } while (remaining != 0);
    }
}
