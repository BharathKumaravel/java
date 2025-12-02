package JAVA_PROBLEMS;
class Ani {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Do extends Ani {
    void sound() {
        System.out.println("Dog barks");
    }

    void sound(String type) {
        System.out.println("Dog sound: " + type);
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Ani a = new Do();
        a.sound();
        Do d = new Do();
        d.sound("loud");
    }
}
