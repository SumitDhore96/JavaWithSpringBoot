import java.util.HashSet;
import java.util.Set;
public class SetDemo {
    public static void main(String[] args) {
        Set<String> courses = new HashSet<>();

        System.out.println(courses.add("Java"));   //true
        System.out.println(courses.add("Python"));//true
        System.out.println(courses.add("Java")); //false, duplicate is not allowed
        
        System.out.println("Set : " +courses); // [Java, Python]
        System.out.println("Size : " +courses.size()); // 2
        System.out.println("Has Java?   " +courses.contains("Java")); // true   
        
    }
}
