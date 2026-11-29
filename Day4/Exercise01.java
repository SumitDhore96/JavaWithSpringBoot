class Person{
    String name;
    int age;
}

class Student extends Person{
    int rollno;
    String branch;
    Student(String name, int age, int rollno, String branch){
        this.name = name;
        this.age = age;
        this.rollno = rollno;
        this.branch = branch;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Roll No: "+rollno);
        System.out.println("Branch: "+branch);
    }
}
public class Exercise01 {
    public static void main(String[] args) {
        Student s1 = new Student("Sumit", 20, 101, "Computer Science");
        s1.display();
    }
}
