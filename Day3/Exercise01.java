/**
 * Exercise01
 */
class Student{
    String name;
    int rollNumber;
    String branch;

    Student(String name, int rollNumber, String branch){
        this.branch=branch;
        this.name=name;
        this.rollNumber=rollNumber;
    }

    void display(){
        System.out.println("Name : "+name);
        System.out.println("Roll Number : "+ rollNumber);
        System.out.println("Branch : "+branch);

    }
}
public class Exercise01 {

    public static void main(String[] args) {
        Student std1 = new Student("Yuvraj", 57, "IT");
        Student std2 = new Student("Shubham", 22, "IT");
        std1.display();
        std2.display();
    }
}