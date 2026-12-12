package practicals;

@FunctionalInterface
interface Greeting {
    void display();
}

@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}

@FunctionalInterface
interface Message {
    void show(String name);
}

public class LambdaDemo {
    public static void main(String[] args) {
        // Lambda with no parameters.
        Greeting greeting = () -> System.out.println("Hello Java!");
        greeting.display();

        // Lambda with parameters and return value.
        Calculator calculator = (a, b) -> a + b;
        System.out.println("Addition: " + calculator.add(10, 20));

        // Lambda with one parameter.
        Message message = name -> System.out.println("Welcome " + name);
        message.show("Rahul");

        // Method reference.
        Message methodReference = System.out::println;
        methodReference.show("Learning Method Reference");

        // Runnable is a built-in functional interface.
        Runnable task = () -> System.out.println("Thread is Running");
        Thread thread = new Thread(task);
        thread.start();
    }
}
