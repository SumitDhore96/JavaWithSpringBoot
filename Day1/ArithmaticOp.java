class ArithmaticOp{
    void basic(int a, int b){
        int num1=a;
        int num2=b;
        
        System.out.println("Sum = "+(num1+num2));
        System.out.println("Difference = "+(num1-num2));      
        System.out.println("Product = "+(num1*num2));
        
        float Q = num1 / num2;
        float R = num1 % num2;
        
        System.out.println("Quotient = "+ Q);
        System.out.println("Remainder = "+ R);
    }

    void rectangle(float lengtgh,float breadth){
        float len = length;
        float bre = breath;

        System.out.println("Area of Rectangle = "+(len*bre));
        System.out.println("Perimeter of rectange = "+ (0.5*len*bre));
    }

    void temperature(float celsius){
        float c = celcius;
        System.out.println("Fahrenheit = "+ (c*(9/5)+32));
    }

    void studentMarks(float a, float b, float c, float d, float e){
        float s1 = a;
        float s2 = b;
        float s3 = c;
        float s4 = d;
        float s5 = e;

        float total= s1+s2+s3+s4+s5;
        double average = total/5;

        System.out.println("Total = "+ total);
        System.out.println("Average = "+ average);

    }

    public static void main(String args[]){
        basic(10,20);
        rectangle(10.3f, 42.3f);
        temperature(30.43f);
        studentMarks(78f, 87f, 89f, 98f, 90f);
    }
}

