public class InstanceInitializerBlock {
    static{
        System.out.println("Static Block");
    }

    {
        System.out.println("Instance Initializer Block");
    }
    InstanceInitializerBlock(){
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        System.out.println("Main Starts");
        InstanceInitializerBlock obj1 = new InstanceInitializerBlock();
        InstanceInitializerBlock obj2 = new InstanceInitializerBlock();
    }

}
