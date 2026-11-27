class Calculator{
    int a,b;
    Calculator(int a,int b){
        this.a=a;
        this.b=b;
    }

    int add(){
        return a+b;
    }

    int subtract(){
        return a-b;
    }

    int multiply(){
        return a*b;
    }

    float divide(){
        if(b==0){
            System.out.println("Division by zero is not allowed");
            return 0;
        }else{
        return (float)a/b;
        }
    }

    void display(){
        System.out.println("Addition : "+add());
        System.out.println("Subtraction : "+subtract());
        System.out.println("Multiplication : "+multiply());
        System.out.println("Division : "+divide());
    }
}
public class Exercise04 {
    public static void main(String[] args) {
        Calculator calc = new Calculator(10,0);
        calc.display();
        
    }
}
