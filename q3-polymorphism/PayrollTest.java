/*
 * Name: ETORNAM WUGAH
 * Student ID: 22458421
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 5000.0),
            new HourlyEmployee("Kojo Asare", "EMP002", 25.0, 180),
            new CommissionEmployee("Akua Boateng", "EMP003",
                    2000.0, 15000.0, 0.10),
            new Intern("Yaw Owusu", "EMP004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\nTOTAL PAYROLL");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\nBONUS CALCULATIONS");
        System.out.printf("Default 10%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom 15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
