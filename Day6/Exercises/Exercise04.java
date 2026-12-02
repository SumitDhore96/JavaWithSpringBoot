class Demo{
Demo(){
    System.out.println("Constructor block is executed");
}
    static{
    System.out.println("Static block is executed");
}

}
public class Exercise04 {
    public static void main(String[] args) {
        System.out.println("Entry point of the code... Main Function");
        Demo d = new Demo();
    }
}
