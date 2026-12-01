import java.util.ArrayList;
import  java.util.List;;
public class ListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Sumit");
        names.add("Rahul");
        names.add("Sumit"); // Duplicate is allowed

        System.out.println(names);
        System.out.println("First: " +names.get(0));
        System.out.println("Size : " +names.size());

        names.set(1, "Rohan");
        names.remove("Rahul");
        System.out.println(names);
        System.out.println("Has Acha?   " +names.contains("Acha"));
    }
}
