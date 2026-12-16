
import java.util.Scanner;
class Vehicle {
    int registrationNumber;
    String brand;
    double rentPerDay;
    Vehicle() {
        System.out.println("Vehicle Default Constructor Called");
        registrationNumber = 0;
        brand = "Not Assigned";
        rentPerDay = 0;
    }
    Vehicle(int registrationNumber, String brand,
            double rentPerDay) {
        System.out.println("Vehicle Parameterized Constructor Called");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor Called");
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }
    void display() {
        System.out.println("Registration Number: "
                           + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}
class Car extends Vehicle {
    int seats;
    boolean ac;
    Car() {
        super();
        System.out.println("Car Default Constructor Called");
        seats = 0;
        ac = false;
    }
    Car(int registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car Parameterized Constructor Called");
        this.seats = seats;
        this.ac = ac;
    }
    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor Called");
        this.seats = c.seats;
        this.ac = c.ac;
    }
    double calculateRent(int days) {
        double rent = rentPerDay * days;
        if (ac == true) {
            rent = rent + (rent * 10 / 100);
        }
        return rent;
    }
    void displayCar() {
        super.display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Car Details:");
        System.out.print("Enter Registration Number: ");
        int reg = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter Rent Per Day: ");
        double rent = sc.nextDouble();
        System.out.print("Enter Number of Seats: ");
        int seats = sc.nextInt();
        System.out.print("AC Available (true/false): ");
        boolean ac = sc.nextBoolean();
        System.out.println("\nCreating Full Details Car:");
        Car c1 = new Car(reg, brand, rent, seats, ac);
        System.out.println("\nCar 1 Details:");
        c1.displayCar();
        System.out.print("\nEnter Rental Days: ");
        int days = sc.nextInt();
        System.out.println("Total Rent: " +c1.calculateRent(days));
        System.out.println("\n");
        System.out.println("Creating Placeholder Car:");
        Car c2 = new Car();
        System.out.println("\nCar 2 Details:");
        c2.displayCar();
        System.out.println("\n");
        System.out.println("Creating Clone Car:");
        Car c3 = new Car(c1);
        System.out.println("\nCar 3 Details:");
        c3.displayCar();
        System.out.print("\nEnter Rental Days for Clone: ");
        int days2 = sc.nextInt();
        System.out.println("Total Rent: " +c3.calculateRent(days2));
        sc.close();
    }
}
