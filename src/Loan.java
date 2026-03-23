import java.time.LocalDate;

public class Loan {
    private double priceOfProperty;
    private double downPayment;
    private double principal;
    private double annualFee;
    private int timePeriod;
    private final LocalDate startingDate;
    private double annualPropertyTax;

    public Loan(){
        startingDate = LocalDate.now();
    }

    public Loan(double priceOfProperty, double downPayment, double annualFee, int timePeriod, double annualPropertyTax){
        this.priceOfProperty = priceOfProperty;
        this.downPayment = downPayment;
        this.annualFee = annualFee;
        this.timePeriod = timePeriod;
        this.annualPropertyTax = annualPropertyTax;
        principal = priceOfProperty - downPayment;
        startingDate = LocalDate.now();
    }

    public double getPriceOfProperty() {
        return priceOfProperty;
    }

    public void setPriceOfProperty(double priceOfProperty) {
        this.priceOfProperty = priceOfProperty;
        principal = priceOfProperty - downPayment;
    }

    public double getDownPayment() {
        return downPayment;
    }

    public void setDownPayment(double downPayment) {
        this.downPayment = downPayment;
        principal = priceOfProperty - downPayment;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getAnnualFee() {
        return annualFee;
    }

    public void setAnnualFee(double annualFee) {
        this.annualFee = annualFee;
    }

    public int getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(int timePeriod) {
        this.timePeriod = timePeriod;
    }

    public LocalDate getStartingDate() {
        return startingDate;
    }

    public double getAnnualPropertyTax() {
        return annualPropertyTax;
    }

    public void setAnnualPropertyTax(double annualPropertyTax) {
        this.annualPropertyTax = annualPropertyTax;
    }
}
