package JAVA_PROBLEMS;


class Demo {

    static {
        System.out.println("Static block runs first.");
    }

    Demo() {
        System.out.println("Constructor runs when object is created.");
    }

    void hello() {
        System.out.println("Hello method executed.");
    }

    public static void main(String[] args) {
        System.out.println("Main method starts.");

        Demo obj = new Demo();  // constructor runs

        obj.hello();           // method runs
    }
}
