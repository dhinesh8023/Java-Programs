class Employee {
    int id;
    String name;
    double basicSalary;
    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    void setDetails(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}
class Manager extends Employee {
    double bonusPercentage;
    int teamSize;
    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }
    double calculateTotalSalary() {
        return basicSalary +
               (basicSalary * bonusPercentage / 100);
    }
    void displayManager() {
        super.display();
        System.out.println("Bonus Percentage: "
                           + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: "
                           + calculateTotalSalary());
    }
}
public class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager(
            101, "Arun", 50000, 20, 5
        );
        System.out.println("Manager 1 Details:");
        m1.displayManager();
        System.out.println("\n-------------------");
        Manager m2 = new Manager();
        System.out.println("Manager 2 Before Updating:");
        m2.displayManager();
        m2.setDetails(102, "Kumar", 40000);
        m2.bonusPercentage = 10;
        m2.teamSize = 3;
        System.out.println("\nManager 2 After Updating:");
        m2.displayManager();
    }
}
