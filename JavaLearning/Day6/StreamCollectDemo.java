import java.util.stream.*;
import java.util.List;

public class StreamCollectDemo {
    public static void main(String[] args) {

        List<String> names = List.of("Asha", "Ramesh", "Suresh", "Ramesh", "Asha");

        List<String> namesStartingWithA = names.stream()
            .filter(name -> name.startsWith("A"))
            .sorted()
            .collect(Collectors.toList());

        System.out.println(namesStartingWithA);
    }
}