package dia4;

public class Employee {

    private String name;
    private int id;
    private String position;
    private double monthlySalary;

    public Employee() {}

    public Employee(String name){
        this(name,0,"Unknown",0.0);
    }

    public Employee(String name, int id){
        this(name,id,"Unknown",0.0);
    }

    public Employee(String name, int id, String position){
        this(name, id,  position, 0.0);
    }

    public Employee(String name, int id, String position, double monthlySalary) {
        this.name = name;
        this.id = id;
        this.position = position;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    //Method for calculating annual salary
    public double calculateAnnualSalary(){
        return this.monthlySalary*12;
    }

    //Method to calculate increase based on percentage
    public void applyIncrease(double percentage){
        if(percentage > 0){
            this.monthlySalary += this.monthlySalary* (percentage/100);
        }

    }

    //Method for print all details at client
    public void printDetails(){
        System.out.printf("\n%-20s: %s%n", "Name", this.name);
        System.out.printf("%-20s: %s%n", "Id Employee", this.id);
        System.out.printf("%-20s: %s%n","Position",this.position);
        System.out.printf("%-20s: %s%n","Monthly Salary: ", this.monthlySalary);

    }
}
