package basic;

public class Employee {
    private String name;
    private int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getters methods
    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    // Setters methods
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void displaySalary() {
        System.out.println("Employee " + name + "  has " + salary);
    }

    // Normal main method
    // public static void main(String[] a){
    //     Employee emp  = new Employee("John", 1000);
    //     emp.displaySalary();
    // }

    // Main method which takes argument
    public static void main(String[] args){
        for(String arg: args){
            System.out.println(arg);
        }
    }
}