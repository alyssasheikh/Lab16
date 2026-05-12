// hourly employee extends employee
public class Hourly extends Employee {
    protected double hoursWorked;

    // constructor
    public Hourly(String name, String address, String phone,
                  String socialSecurityNumber, double payRate) {
        super(name, address, phone, socialSecurityNumber, payRate);
        hoursWorked = 0.0;
    }

    // add hours worked
    public void addHours(double hours) {
        hoursWorked += hours;
    }

    // pay method
    public double pay() {
        double payment = payRate * hoursWorked;
        hoursWorked = 0.0;
        return payment;
    }

    // tostring method
    public String toString() {
        return "hourly employee\n" + super.toString() + 
               "\ncurrent hours=" + hoursWorked;
    }
}
