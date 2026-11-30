
import java.util.Scanner;
 
interface Bookable {
    void book();
    void cancel();
}
 
abstract class Table {
    private int number;
    private int capacity;
    private boolean booked;
 
    public Table(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
        booked = false;
    }
 
    public int getNumber() {
        return number;
    }
 
    public int getCapacity() {
        return capacity;
    }
 
    public boolean isBooked() {
        return booked;
    }
 
    public void setBooked(boolean booked) {
        this.booked = booked;
    }
 
    abstract void showInfo();
}
 
class SmallTable extends Table {
 
    public SmallTable(int number, int capacity) {
        super(number, capacity);
    }
 
    @Override
    void showInfo() {
        System.out.println("Small Table");
        System.out.println("Number: " + getNumber());
        System.out.println("Capacity: " + getCapacity() + " Persons");
        System.out.println("Status: " + (isBooked() ? "Booked" : "Available"));
    }
}
 
class FamilyTable extends Table {
 
    public FamilyTable(int number, int capacity) {
        super(number, capacity);
    }
 
    @Override
    void showInfo() {
        System.out.println("Family Table");
        System.out.println("Number: " + getNumber());
        System.out.println("Capacity: " + getCapacity() + " Persons");
        System.out.println("Status: " + (isBooked() ? "Booked" : "Available"));
    }
}
 
class Reservation implements Bookable {
    private String customerName;
    private Table table;
    private boolean active;
 
    public Reservation(String customerName, Table table) {
        this.customerName = customerName;
        this.table = table;
        active = false;
    }
 
    @Override
    public void book() {
        if (table.isBooked()) {
            System.out.println("\nTable is already booked!");
        } else {
            table.setBooked(true);
            active = true;
            System.out.println("\nReservation Successful!");
        }
    }
 
    @Override
    public void cancel() {
        if (active) {
            table.setBooked(false);
            active = false;
            System.out.println("\nReservation Cancelled!");
        } else {
            System.out.println("\nNo active reservation to cancel!");
        }
    }
 
    public void showReservation() {
        System.out.println("\nCustomer: " + customerName);
        table.showInfo();
        System.out.println("Reservation Status: " +
                (active ? "Active" : "Cancelled"));
    }
}
 
public class Main {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        Table table1 = new SmallTable(1, 2);
        Table table2 = new FamilyTable(2, 6);
 
        System.out.println("Welcome to Restaurant System");
        System.out.println("----------------------------");
        System.out.println("1. Small Table");
        System.out.println("2. Family Table");
 
        System.out.println("\nAvailable Tables:");
        System.out.println("-----------------");
 
        table1.showInfo();
 
        System.out.println("\n-----------------");
 
        table2.showInfo();
 
        System.out.print("\nChoose table: ");
        int choice = input.nextInt();
        input.nextLine();
 
        if (choice == 1 || choice == 2) {
 
            Table selectedTable;
 
            if (choice == 1) {
                selectedTable = table1;
            } else {
                selectedTable = table2;
            }
 
            if (selectedTable.isBooked()) {
                System.out.println("\nTable is already booked!");
            } else {
 
                System.out.print("\nEnter your name: ");
                String name = input.nextLine();
 
                Reservation reservation =
                        new Reservation(name, selectedTable);
 
                reservation.book();
                reservation.showReservation();
 
                System.out.print("\nCancel reservation? (1 Yes / 0 No): ");
                int answer = input.nextInt();
 
                if (answer == 1) {
                    reservation.cancel();
                    reservation.showReservation();
                }
            }
 
        } else {
            System.out.println("Invalid Choice!");
        }
 
        input.close();
    }
}
