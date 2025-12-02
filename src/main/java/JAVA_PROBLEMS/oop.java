package JAVA_PROBLEMS;


interface AnimalActions {
    void sound();
}

class Animal implements AnimalActions {
    private String name;

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    public void sound() {
        System.out.println("Cat meows");
    }
}

public class oop {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.setName("Generic");
        a.sound();

        Animal dog = new Dog();
        dog.setName("Tommy");
        dog.sound();

        Animal cat = new Cat();
        cat.setName("Kitty");
        cat.sound();

        System.out.println(a.getName());
        System.out.println(dog.getName());
        System.out.println(cat.getName());
    }
}
