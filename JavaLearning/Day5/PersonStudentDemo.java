package Day5;

public class PersonStudentDemo {
    public static void main(String arg[]){
        Student s1 = new Student("Mayur", 20, 101, "IT");
        s1.display();
    }
}

class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

class Student extends Person{
    int rollNumber;
    String branch;

    Student(String name, int age, int rollNumber, String branch){
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    void display(){
        super.display();
        System.out.println("Roll No: " + rollNumber + " | Branch: " + branch);
    }
}