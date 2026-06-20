
interface TaxCalculator {

    double calculateTax(double amount);

    String getRegion();
}

class USTaxCalculator implements TaxCalculator {
    @Override
    public double calculateTax(double amount) {
        return amount * 0.10;
    }
    
    @Override
    public String getRegion() {
        return "US";
    }
}

class EUTaxCalculator implements TaxCalculator {

    @Override
    public double calculateTax(double amount) {
        return amount * 0.15;
    }
    
    @Override
    public String getRegion() {
        return "EU";
    }
}

class OrderProcessor {

    private final TaxCalculator taxCalculator;

    public OrderProcessor(TaxCalculator taxCalculator) {
        this.taxCalculator = taxCalculator;
    }

    public void process(double amount) {
        System.out.println("The Tax calculation for this country " + taxCalculator.getRegion() + " is " + taxCalculator.calculateTax(amount));
    }
}

public class Main {

    public static void main(String[] args){
        USTaxCalculator us = new USTaxCalculator();
        EUTaxCalculator eu = new EUTaxCalculator();
        OrderProcessor obj = new OrderProcessor(eu);
        obj.process(1000);
    }
}
