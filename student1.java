package student1;

public class student1 {

    String name;
    int rollNo;

    void display() {
        String college = "ABC Engineering College";

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }

    public static void main(String[] args) {

        student1 s = new student1();

        s.name = "Raj";
        s.rollNo = 101;

        s.display();
    }
}