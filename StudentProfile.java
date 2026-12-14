class Student {

    int rollNo;
    String name;
    int age;

    // Constructor
    Student(int rollNo, String name, int age) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
    }

    // Method to display student information
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("-------------------");
    }
}

public class StudentProfile {

    public static void main(String[] args) {

        Student s1 = new Student(1, "Rahul", 20);
        Student s2 = new Student(2, "Priya", 19);
        Student s3 = new Student(3, "Amit", 21);

        s1.display();
        s2.display();
        s3.display();
    }
}