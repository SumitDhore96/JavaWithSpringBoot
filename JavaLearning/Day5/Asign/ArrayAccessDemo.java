package Day5.Asign;

public class ArrayAccessDemo {
    public static void main(String arg[]){
        int arr[] = {10, 20, 30, 40};
        int index = 5;

        try {
            System.out.println("Value at index " + index + ": " + arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index! Please choose an index between 0 and " + (arr.length - 1));
        }
    }
}