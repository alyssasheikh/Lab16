public class Executive extends Employee {
    protected double bonus;

    public Executive(String name, String address, String phone,
                     String socialSecurityNumber, double payRate) {
        super(name, address, phone, socialSecurityNumber, payRate);
        bonus = 0.0;
    }

    public void awardBonus(double execBonus) {
        bonus = execBonus;
    }

    public double pay() {
        double payment = payRate + bonus;
        bonus = 0.0;
        return payment;
    }

    public String toString() {
        return "executive\n" + super.toString() + "\nbonus=" + bonus;
    }
}