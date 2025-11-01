abstract class Animal {
    Animal() {
        System.out.println("All Animal.......");
    }
    abstract void sound();
}

// Dog class inherits Animal
class Dog extends Animal {
    Dog() {
        super(); // calling Animal class constructor
    }

    // Implementation of abstract method
    void sound() {
        System.out.println("Dog is Barking");
    }
}

// Cat class inherits Animal
class Cat extends Animal {
    Cat() {
        super(); // calling Animal class constructor
    }

    // Implementation of abstract method
    void sound() {
        System.out.println("Cat is Meowing");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();  

        Cat c = new Cat();
        c.sound(); 
    }
}
