//varags example (Variable Arguments)
public class Exercise06 {
    static int sum(int... numbers){
        int total = 0;
        for (int num : numbers){
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {

        System.out.println("Sum= " + sum(10,30));
        System.out.println("Sum= " + sum(23,2,421,342,314));
        
    }
}
