package JAVA_PROBLEMS;


class Person {
    private String name;
    protected int age;
    public void setName(String n) {
        name = n;
    }
    public void show() {
        System.out.println(name + " " + age);
    }
}
public class AccessSpecifier {

    public static void main(String[] args) {
        Person p = new Person();
        p.setName("Bharath");
        p.age = 25;
        p.show();
    }
}
