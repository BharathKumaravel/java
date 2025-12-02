package JAVA_PROBLEMS;

public class keyword {
    public static void main(String[] args) {
        Child1 c = new Child1();
        c.display();
    }
}
class Parent1 {
    final int value = 10;
    static String message = "Static Message";

    void display() {
        System.out.println("Parent display");
    }
}

class Child1 extends Parent1 {
    void display() {
        super.display();
        System.out.println("Child display");
        System.out.println(message);
        System.out.println(value);
    }
}



