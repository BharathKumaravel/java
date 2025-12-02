package JAVA_PROBLEMS;

public class HierarchicalInheritance {
    public static void main(String[] args) {
        child1 obj1 = new child1();
        child2 obj2 = new child2();
        obj1.show();
        obj1.child1();
        obj2.show();
        obj2.child2();
    }
}
class parents {
    void show() {
        System.out.println("Hello");
    }
}

class child1 extends parents {
    void child1() {
        System.out.println("Bharath");
    }
}

class child2 extends parents {
    void child2() {
        System.out.println("World");
    }
}


