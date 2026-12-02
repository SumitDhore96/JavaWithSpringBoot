class Student {
    static String institute= "SCOE";
    int rollno;

    Student(int rollno){
        this.rollno=rollno;
    }

    static void displayInstitute(){
        System.out.println("Institute : "+institute);
    }
    
}

public class StaticDemo{
    public static void main(String[] args) {
        Student std1 = new Student(101);
        Student std2 = new Student(102);
        std1.displayInstitute();
        std2.displayInstitute();

        std1.rollno=30;
        System.out.println("Roll Number of Student 1 : "+std1.rollno);
        System.out.println("Roll Number of Student 2 : "+std2.rollno);
        std1.institute= "MIT";
        System.out.println(std1.institute);
        System.out.println(std2.institute);
    }
}
