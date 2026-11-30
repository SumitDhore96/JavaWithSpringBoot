import  java.util.EmptyStackException;
import java.util.*;
public class MultiCatch {
    public static void main(String[] args) {
        try {
            int[] arr = new int[5];
            arr[10] = 50; // This will throw ArrayIndexOutOfBoundsException
        }  
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array position");
        }
        catch (ExceptionEx e) {
            System.out.println("Some other problem occured");
        }
        finally {
            System.out.println("Execution completed.");
        }
    }    
}
