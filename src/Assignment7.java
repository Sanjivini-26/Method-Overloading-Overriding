class DataProcessor {

    void processData(int number) {
        System.out.println("Processing Integer Data: " + number);
    }

    void processData(String text) {
        System.out.println("Processing String Data: " + text);
        int length = text.length();
        processData(length);
    }
}

class Animal {

    void makeSound() {
        System.out.println("Animal makes a generic sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

public class Assignment7 {

    public static void main(String[] args) {

        System.out.println("---- METHOD OVERLOADING DEMONSTRATION ----");

        DataProcessor processor = new DataProcessor();
        processor.processData(25);

        System.out.println();

        processor.processData("Java");

        System.out.println("\n---- METHOD OVERRIDING DEMONSTRATION ----");

        Animal animal = new Animal();
        animal.makeSound();

        Animal dog = new Dog();
        dog.makeSound();
    }
}
