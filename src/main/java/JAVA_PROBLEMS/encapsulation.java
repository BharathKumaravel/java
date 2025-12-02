package JAVA_PROBLEMS;

class Student {
    private String name;
    private int age;

    public void setName(String n) {
        name = n;
    }

    public void setAge(int a) {
        age = a;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
public class encapsulation {

    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Bharath");
        s.setAge(22);
        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}
