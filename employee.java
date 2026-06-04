package employee;

public class employee {

    int basicSalary;

    void calculateSalary() {
        int bonus = 5000;
        int totalSalary = basicSalary + bonus;

        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }

    public static void main(String[] args) {

        employee e = new employee();

        e.basicSalary = 30000;

        e.calculateSalary();
    }
}