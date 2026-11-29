class Student {
        int rollNo;
        String name;
        double m1, m2, m3;

        void setDetails(int r, String n, double a, double b, double c) {
            rollNo = r;
            name = n;
            m1 = a;
            m2 = b;
            m3 = c;
        }

        double total() {
            return m1 + m2 + m3;
        }

        double percentage() {
            return total() / 3;
        }

        void display() {
            System.out.println(rollNo + " " + name + " Total: " + total() + " Percentage: " + percentage());
        }
    }

    public class StudentDemo {
        public static void main(String[] args) {        
            Student s1=new Student(), s2=new Student();        
            s1.setDetails(101,"Rahul",80,85,90);        
            s2.setDetails(102,"Priya",75,88,92);        
            s1.display(); s2.display();    }
}