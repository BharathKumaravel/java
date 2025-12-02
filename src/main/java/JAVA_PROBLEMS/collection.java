package JAVA_PROBLEMS;
import java.util.*;

public class collection {
        public static void main(String[] args) {

            List<String> list = new ArrayList<>();
            list.add("A");
            list.add("B");
            list.add("C");

            Set<String> set = new HashSet<>();
            set.add("X");
            set.add("Y");
            set.add("Z");

            Map<Integer, String> map = new HashMap<>();
            map.put(1, "One");
            map.put(2, "Two");
            map.put(3, "Three");

            System.out.println(list);
            System.out.println(set);
            System.out.println(map);
        }
    }
