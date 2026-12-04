package Day4;

public class StudentDemoAssign {
    public static void main(String[] args) {
        Student s1 = new Student("Mayur", 101 , "IT");
        Student s2 = new Student("Shubham", 105 , "CS");

        s1.display();
        s2.display();
    }
}
    class Student{
        String name;
        int rollNumber;
        String branch;

        Student(String name, int rollNumber, String branch){
            this.name = name;
            this.rollNumber = rollNumber;
            this.branch = branch;
        }
        void display(){
            System.out.println("Name: " + name + "| Roll no: " + rollNumber + "| Branch: " + branch);
        }
    }

