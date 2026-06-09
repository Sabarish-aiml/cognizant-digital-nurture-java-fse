class Animal {
    String sound = "sounds";

    public void makeSound() {
        System.out.println("Animal sound: " + sound);
    }
}

class Dog extends Animal {
    String sound = "bark";

    public void makeSound() {
        System.out.println("Dog sound: " + sound);
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        a.makeSound();
        d.makeSound();
    }

}