package dia4;

public class MainEmployee {
    public static void main(String[] args) {

        Employee employee1 = new Employee();

        Employee employee2 = new Employee(
                "Jacob");

        Employee employee3 = new Employee(
                "David F. Kennedy",
                12);

        Employee employee4 = new Employee(
                "Taylor Smith",
                345,
                "Devops Engineer");

        Employee employee5 = new Employee(
                "Joaquin R. Stank",
                444,
                "Data Engineer",
                5000.00);

        //Print details
        employee1.printDetails();
        employee2.printDetails();
        employee3.printDetails();
        employee4.printDetails();
        employee5.printDetails();

        //print annual salary employee 5
        System.out.println("\n**Print Annual Salary for employee 5 at the company**");
        System.out.printf("%-30s: %s%n","Name",employee5.getName());
        System.out.printf("%-30s: %s%n","Annual Salary",employee5.calculateAnnualSalary());

        //Print Increase 10%
        employee5.applyIncrease(10.00);
        System.out.printf("%-30s: %s%n","New Salary, after increase 10%", employee5.getMonthlySalary());



    }
}
