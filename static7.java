class Vehicle {
    String regNo;
    String type;
    static int count = 0;

    Vehicle(String regNo, String type) {
        this.regNo = regNo;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Vehicle Type: " + type);
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + count);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.type.equals(v2.type);
    }
}

public class static7 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.displayCount();

        System.out.println("Same Category: "
                + Vehicle.compareCategory(v1, v3));
    }
}