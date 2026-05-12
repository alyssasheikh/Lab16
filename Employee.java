// employee superclass
public class Employee {
    protected String name;
    protected String address;
    protected String phone;
    protected String socialSecurityNumber;
    protected double payRate;

    // constructor
    public Employee(String name, String address, String phone, 
                    String socialSecurityNumber, double payRate) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.socialSecurityNumber = socialSecurityNumber;
        this.payRate = payRate;
    }

    // pay method (to be overridden)
    public double pay() {
        return 0.0;
    }

    // tostring method
    public String toString() {
        return "name=" + name + "\naddress=" + address + 
               "\nphone=" + phone + "\nssn=" + socialSecurityNumber;
    }
}