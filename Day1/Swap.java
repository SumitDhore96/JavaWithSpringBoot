class Swap{
    public static void main(String srgs[]){
        a=20;
        b=43;
        temp=0;

        System.out.println("Before Swap : " + "a="+ a + "b=" + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("After Swap : " + "a="+ a + "b=" + b);

    }
}