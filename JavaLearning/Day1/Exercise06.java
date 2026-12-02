class Exercise06{
    public static void main(String srgs[]){
        
        int a = 20;
        int b = 43;
        int temp = 0;

        System.out.println("Before Swap");
        System.out.println("A="+a);
        System.out.println("B="+b);


        temp = a;
        a = b;
        b = temp;

        System.out.println("After Swap");
        System.out.println("A="+a);
        System.out.println("B="+b);

    }
}