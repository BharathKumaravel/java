package JAVA_PROBLEMS;

public class singleInheritance {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.display();
    }
}
class A {
    void show() {
        System.out.println("Hello");
    }
}

class B extends A {
    void display() {
        System.out.println("world");
    }
}

