package Day4;

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee(501, "Mayur", 500000.0);
        Employee e2 = new Employee(505, "Ishan", 450000.0);

        e1.displayDetails();
        e2.displayDetails();
    }
}
    class Employee{
        int empID;
        String name;
        double salary;

        Employee(int empID,String name,double salary){
            this.empID=empID;
            this.name= name;
            this.salary= salary;
        }
        void displayDetails(){
            System.out.println("Emp ID: " + empID +"Name: " + name + "| Salary: " + salary);
        }
    }

