class ShoppingCart {
    String name;
    int products;
    static int totalProducts = 0;

    ShoppingCart(String name) {
        this.name = name;
        products = 0;
    }

    void addProducts(int n) {
        products += n;
        totalProducts += n;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Products: " + products);
    }

    static void displayTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class static5 {
    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Kumar");
        ShoppingCart c3 = new ShoppingCart("Rahul");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        ShoppingCart.displayTotal();
    }
}