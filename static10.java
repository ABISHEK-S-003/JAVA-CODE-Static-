class Product {
    int id;
    String name;
    double price;

    static double tax;

    static {
        tax = 18.0;
        System.out.println("Inventory System Loaded");
    }

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }

    static void changeTax(double t) {
        tax = t;
    }

    static void calculatePrice(double price) {
        double total = price + (price * tax / 100);
        System.out.println("Final Price: " + total);
    }
}

public class static10 {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Tablet", 15000);

        p1.display();
        Product.calculatePrice(p1.price);

        p2.display();
        Product.calculatePrice(p2.price);

        p3.display();
        Product.calculatePrice(p3.price);

        System.out.println("After changing tax:");

        Product.changeTax(12.0);

        Product.calculatePrice(p1.price);
        Product.calculatePrice(p2.price);
        Product.calculatePrice(p3.price);
    }
}