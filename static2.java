class BankAccount {
    int accno;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accno, double balance) {
        this.accno = accno;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + balance);
    }

    static void changeRate(double rate) {
        interestRate = rate;
    }

    static void calculateInterest(double balance) {
        double interest = balance * interestRate / 100;
        System.out.println("Interest: " + interest);
    }
}

public class static2 {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, 10000);
        BankAccount b2 = new BankAccount(102, 20000);

        b1.display();
        BankAccount.calculateInterest(b1.balance);

        b2.display();
        BankAccount.calculateInterest(b2.balance);

        System.out.println("After changing interest rate:");

        BankAccount.changeRate(8.0);

        BankAccount.calculateInterest(b1.balance);
        BankAccount.calculateInterest(b2.balance);
    }
}