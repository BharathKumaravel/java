package JAVA_PROBLEMS;

public class multilevelInhe {
    public static void main(String[] args) {
    child obj = new child();
    obj.show();
    obj.display();
    obj.print();
}
}
class GrandParent {
    void show() {
        System.out.println("Hello");
    }
}

class Parent extends GrandParent {
    void display() {
        System.out.println("Bharath");
    }
}

class child extends Parent {
    void print() {
        System.out.println("How are you");
    }
}

