package Day5;

public class MultiLevelDemo {
    public static void main(String arg[]){
        Manager m = new Manager();
        m.displayAll();
    }
}

class Person3{
    String name = "Mayur";
    int age = 25;
}

class Employee3 extends Person3{
    int empId = 501;
    double salary = 60000.0;
}

class Manager extends Employee3{
    String department = "IT";

    void displayAll(){
        System.out.println("Name: " + name + " | Age: " + age);
        System.out.println("Emp ID: " + empId + " | Salary: " + salary);
        System.out.println("Department: " + department);
    }
}