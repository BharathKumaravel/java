package JAVA_PROBLEMS;
import java.util.*;
public class map{
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Bharath");
        map.put(2, "Kumar");
        map.put(3, "Arun");

        map.putAll(Map.of(4, "Vishnu", 5, "Rahul"));

        System.out.println(map.get(3));

        map.replace(2, "Kumaravel");
        System.out.println(map);

        System.out.println(map.containsKey(4));
        System.out.println(map.containsValue("Arun"));

        System.out.println(map.size());
        System.out.println(map.isEmpty());

        map.remove(5);
        System.out.println(map);

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        System.out.println(map.keySet());
        System.out.println(map.values());

        map.clear();
        System.out.println(map);
    }
}

