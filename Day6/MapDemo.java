import java.util.HashMap;
import java.util.Map;
public class MapDemo {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(101,"Asha");
        students.put(102,"Ramesh");
        students.put(103,"Amit");   
        students.put(101,"Amit"); // Duplicate key is not allowed, value will be replaced

        System.out.println("Get 102 : " +students.get(102)); // Ramesh
        System.out.println("Map : " +students); // {101=Amit, 102
        System.out.println("Size : " +students.size()); // 3        
        System.out.println("Has 101?   " +students.containsKey(101)); // true

        // Iterating over the map
        for(Map.Entry<Integer, String> entry : students.entrySet()) { // Map.Entry is a key-value pair
            System.out.println(entry.getKey() + " : " +entry.getValue());// 101 : Amit
        }
    }
    
}
