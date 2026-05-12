// driver program to test all employee types
public class Staff {
    public static void main(String[] args) {
        // increase size to 8
        Employee[] staffList = new Employee[8];

        // existing employees
        staffList[0] = new Executive("Sam", "123 Main Line", 
            "555-0469", "123-45-6789", 2423.07);
        staffList[1] = new Employee("Carla", "456 Off Line", 
            "555-0101", "987-65-4321", 1246.15);
        staffList[2] = new Hourly("Hany", "789 Off Tor", 
            "555-0000", "111-22-3333", 10.55);
        staffList[3] = new Volunteer("Norm", "987 Suds", 
            "555-1212", "000-00-0000");

        // add two commissioned employees
        staffList[4] = new Commission("John Doe", "123 Oak St", 
            "555-1234", "444-55-6666", 6.25, 0.20);
        staffList[5] = new Commission("Jane Smith", "456 Pine St", 
            "555-5678", "777-88-9999", 9.75, 0.15);

        // volunteer and executive from class
        staffList[6] = new Volunteer("Tim", "321 Elm St", 
            "555-3333", "222-33-4444");
        staffList[7] = new Executive("Sue", "654 Maple St", 
            "555-7777", "555-66-7777", 3000.00);

        // set hours for hourly and commission employees
        ((Hourly)staffList[2]).addHours(35); // hany
        ((Commission)staffList[4]).addHours(35); // john doe
        ((Commission)staffList[4]).setSales(400.0); // john doe sales
        ((Commission)staffList[5]).addHours(40); // jane smith
        ((Commission)staffList[5]).setSales(950.0); // jane smith sales

        // set executive bonuses
        ((Executive)staffList[0]).awardBonus(500.00);
        ((Executive)staffList[7]).awardBonus(1000.00);

        // print all employees and their pay
        for (int i = 0; i < staffList.length; i++) {
            System.out.println("\n" + staffList[i]);
            System.out.println("pay: $" + staffList[i].pay());
        }
    }
}