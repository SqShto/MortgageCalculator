import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
            }
        } while (true);
        loan.setAnnualFee(askForFee("Annual fee in %:"));
        loan.setTimePeriod(askForTimePeriod());
        loan.setAnnualPropertyTax(askForPropertyTax());
        return loan;
    }

    private double askForMoneyInput(String message) {
        System.out.println(message);
        double moneyInput = scanner.nextDouble();
        if (moneyInput < 0) {
            System.out.println("Invalid input, number must be higher than 0");
            return askForMoneyInput(message);
        }
        return moneyInput;
    }

    private double askForFee(String message) {
        System.out.println(message);
        double fee = scanner.nextDouble();
        if (fee < 0 || fee > 100) {
            System.out.println("Invalid input, number must be between 0 and 100");
            return askForFee(message);
        }
        return fee / 100;
    }

    private int askForTimePeriod() {
        System.out.println("Time Period:");
        int timeP = scanner.nextInt();
        if (timeP < 1 || timeP > 40) {
            System.out.println("Invalid input, number must be between 1-40");
        }
        return timeP * 12;
    }

    private double askForPropertyTax() {
        System.out.println("Do you wish to enter annual property tax. y/n");
        if (scanner.next().equals("y")) {
            return askForMoneyInput("Please input your tax:");
        } else if (scanner.next().equals("n")) {
            return 0;
        } else askForPropertyTax();
        return 0;
    }

    public void printTable(Loan loan, double principal, double interest, double totalMonthly, double remaining, double monthlyTax) {
        int count = 1;
        LocalDate date = loan.getStartingDate();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        String formattedDate = loan.getStartingDate().format(formatter);
        System.out.println("Summary:" + "\n");
        System.out.printf("Monthly P&I = %.2f",principal);
        System.out.printf(" & %.2f",interest);
        System.out.printf("; Monthly Tax = %.2f", monthlyTax);
        System.out.printf("; Total monthly = %.2f", totalMonthly + monthlyTax);
        System.out.printf("; Total interest = %.2f", loan.getAnnualFee());
        System.out.print("; Payoff Date = " + loan.getStartingDate() + "\n");
        System.out.println("\n" + "# |  Date  | Principal | Interest | (Tax) | Total | Balance");
        do {
            System.out.println();
            System.out.printf("%-3d| ", count);
            System.out.print(formattedDate + " | ");
            System.out.printf("%-6.2f | ", principal);
            System.out.printf("%-7.2f | ", interest);
            System.out.printf("%-4.2f | ", monthlyTax);
            System.out.printf("%-7.2f | ", totalMonthly + monthlyTax);
            System.out.printf("%-8.2f | ", remaining);
            count++;
            remaining = remaining - principal - monthlyTax;
            date = date.plusMonths(1);
            formattedDate = date.format(formatter);
            if (count % 120 == 0) {
                System.out.println("\n" + "120 entries printed, do you wish to continue? [Enter/q]");
                if (scanner.nextLine().equals("q")) {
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
        System.out.printf("Monthly P&I = %.2f",principal);
        System.out.printf(" & %.2f",interest);
        System.out.printf("; Total monthly = %.2f", totalMonthly);
        System.out.printf("; Total interest = %.2f", loan.getAnnualFee());
        System.out.print("; Payoff Date = " + loan.getStartingDate() + "\n");
        System.out.println("\n" + "#  | Date  | Principal | Interest | Total | Balance");
        do {
            System.out.println();
            System.out.printf("%-3d| ", count);
            System.out.print(formattedDate + " | ");
            System.out.printf("%-6.2f | ", principal);
            System.out.printf("%-7.2f | ", interest);
            System.out.printf("%-7.2f | ", totalMonthly);
            System.out.printf("%-8.2f | ", remaining);

            count++;
            remaining = remaining - principal;
            date = date.plusMonths(1);
            formattedDate = date.format(formatter);
            if (count % 120 == 0) {
                System.out.println("\n" + "120 entries printed, do you wish to continue? [Enter/q]");
                if (scanner.nextLine().equals("q")) {
                    break;
                }
            }
        } while (remaining != 0);
    }
}
