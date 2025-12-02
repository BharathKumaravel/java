package JAVA_PROBLEMS;
import java.util.*;
public class list {



        public static void main(String[] args) {

            List<String> names = new ArrayList<>();
            names.add("Bharath");
            names.add("Kumar");
            names.add("Arun");

            List<String> extraNames = Arrays.asList("Vishnu", "Rahul");
            names.addAll(extraNames);

            for (String name : names) {
                System.out.println(name);
            }

            System.out.println(names.get(2));

            names.set(1, "Kumaravel");
            System.out.println(names);

            System.out.println(names.contains("Arun"));
            System.out.println(names.indexOf("Vishnu"));
            System.out.println(names.size());

            names.remove("Rahul");
            System.out.println(names);

            System.out.println(names.isEmpty());

            names.clear();
            System.out.println(names);
        }
    }


