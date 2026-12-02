
public class Exercise05 {
    static{
        System.out.println("Static Block");
    }

    {
        System.out.println("Instance Initializer Block");
    }
    Exercise05(){
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        System.out.println("Main Starts");
        Exercise05 obj1 = new Exercise05();
        Exercise05 obj2 = new Exercise05();
    }

}
