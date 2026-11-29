
class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {
    String specialization;
    double fee;

    Doctor(String n, int a, String sp, double fee) {
        super(n, a);
        specialization = sp;
        this.fee = fee;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Fee: " + fee);
    }
}

class Patient extends Person {
    String disease, doctorAssigned;

    Patient(String n, int a, String disease, String doctor) {
        super(n, a);
        this.disease = disease;
        doctorAssigned = doctor;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctorAssigned);
    }
}

public class HospitalDemo {
    public static void main(String[] args) {
        Person d = new Doctor("Dr. Sharma", 45,
                              "Cardiologist", 800);

        Person p = new Patient("Rahul", 25,
                               "Fever", "Dr. Sharma");

        System.out.println("DOCTOR");
        d.display();

        System.out.println("\nPATIENT");
        p.display();
    }
}
