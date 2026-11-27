
/**
 * Exercise01
 */
class Student{
    String name;
    double salary;

    Student(String name, double salary){
        this.name=name;
        this.salary=salary;
    }

    void display(){
        System.out.println("Name : "+name);
        System.out.println("Salary : "+ salary);

    }
}
public class Exercise02{

    public static void main(String[] args) {
        Student std1 = new Student("Yuvraj", 57000);
        Student std2 = new Student("Shubham", 20000);
        std1.display();
        System.out.println("----------------------------------------------------------------");
        std2.display();
    }
}