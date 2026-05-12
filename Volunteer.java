public class Volunteer extends Employee {
    public Volunteer(String name, String address, String phone,
                     String socialSecurityNumber) {
        super(name, address, phone, socialSecurityNumber, 0.0);
    }

    public double pay() {
        return 0.0;
    }

    public String toString() {
        return "volunteer\n" + super.toString();
    }
}