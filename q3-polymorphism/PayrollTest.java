// Terkpetey Ishmael Teye
// ID; 22466192
// question 3
public class PayrollTest {

    public static void main(String[] args) {

        
        Employee employee1 = new Employee("John", "S001", 3000);

        HourlyEmployee employee2 =
                new HourlyEmployee("Mary", "S002", 20, 170);

        CommissionEmployee employee3 =
                new CommissionEmployee("Peter", "S003", 2000, 10000, 0.05);

        Intern employee4 = new Intern("Sarah", "S004");

        
        Employee[] staff = {
            employee1,
            employee2,
            employee3,
            employee4
        };

        
        System.out.println("===== STAFF PAYROLL REPORT =====");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("--------------------------------");
        }

        
        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        
        System.out.println("\n===== BONUS REPORT =====");

        System.out.printf("10%% Bonus for John: GHS %.2f%n",
                Payroll.calculateBonus(employee1));

        System.out.printf("15%% Bonus for John: GHS %.2f%n",
                Payroll.calculateBonus(employee1, 15));

        
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}