// commission employee extends hourly
public class Commission extends Hourly {
    // new instance variables
    protected double totalSales;
    protected double commissionRate;

    // constructor
    // parameters: name, address, phone, ssn, payRate, commissionRate
    public Commission(String name, String address, String phone,
                      String socialSecurityNumber, double payRate, 
                      double commissionRate) {
        super(name, address, phone, socialSecurityNumber, payRate);
        this.commissionRate = commissionRate;
        totalSales = 0.0; // initialize total sales to 0
    }

    // set total sales
    public void setSales(double sales) {
        totalSales = sales;
    }

    // pay method - calls parent pay and adds commission
    public double pay() {
        double hourlyPay = super.pay(); // get pay from hours worked
        double commissionPay = totalSales * commissionRate;
        totalSales = 0.0; // reset total sales to 0
        return hourlyPay + commissionPay;
    }

    // tostring method
    public String toString() {
        return "commission employee\n" + super.toString() + 
               "\ntotal sales=" + totalSales + 
               "\ncommission rate=" + commissionRate;
    }
}