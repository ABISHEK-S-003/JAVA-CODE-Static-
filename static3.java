class Employee {
    int id;
    String name;
    double salary;
    static int count = 0;
    static int nextId = 1001;

    Employee(String name, double salary) {
        this.id = nextId++;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    static void displayCount() {
        System.out.println("Total Employees: " + count);
    }
}

public class static3 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Kumar", 30000);
        Employee e3 = new Employee("Rahul", 28000);
        Employee e4 = new Employee("Vijay", 35000);
        Employee e5 = new Employee("Abi", 32000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayCount();
    }
}