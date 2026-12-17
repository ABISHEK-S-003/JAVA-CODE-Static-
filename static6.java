class Consumer {
    int consumerNo;
    double units;
    static double price = 5.50;

    Consumer(int consumerNo, double units) {
        this.consumerNo = consumerNo;
        this.units = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNo);
        System.out.println("Units: " + units);
    }

    static void changePrice(double p) {
        price = p;
    }

    static void calculateBill(double units) {
        System.out.println("Bill Amount: " + (units * price));
    }
}

public class static6 {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        c1.display();
        Consumer.calculateBill(c1.units);

        c2.display();
        Consumer.calculateBill(c2.units);

        System.out.println("After changing price:");

        Consumer.changePrice(7.0);

        Consumer.calculateBill(c1.units);
        Consumer.calculateBill(c2.units);
    }
}