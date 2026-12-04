package Day4;

class Voter {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void checkEligibility() {
        if (age >= 18) {
            System.out.println(name + " (Age: " + age + ") is eligible to vote.");
        } else {
            System.out.println(name + " (Age: " + age + ") is NOT eligible to vote.");
        }
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
        Voter v1 = new Voter();
        v1.setName("Rohit");
        v1.setAge(20);
        v1.checkEligibility();

        Voter v2 = new Voter();
        v2.setName("Aarav");
        v2.setAge(16);
        v2.checkEligibility();
    }
}