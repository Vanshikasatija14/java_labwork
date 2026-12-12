package practicals;

class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

class Display {
    public <T> void show(T data) {
        System.out.println("Value: " + data);
    }
}

class NumberBox<T extends Number> {
    private final T number;

    NumberBox(T number) {
        this.number = number;
    }

    void display() {
        System.out.println("Number: " + number);
    }
}

public class GenericsDemo {
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<>();
        integerBox.setValue(100);
        System.out.println("Integer: " + integerBox.getValue());

        Box<String> stringBox = new Box<>();
        stringBox.setValue("Hello Java");
        System.out.println("String: " + stringBox.getValue());

        Display display = new Display();
        display.show(500);
        display.show("Generics Example");

        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(25.5);
        System.out.println("Double: " + doubleBox.getValue());

        NumberBox<Integer> numberBox = new NumberBox<>(50);
        numberBox.display();

        Box<Integer> wildcardBox = new Box<>();
        wildcardBox.setValue(200);
        displayBox(wildcardBox);
    }

    public static void displayBox(Box<?> box) {
        System.out.println("Wildcard: " + box.getValue());
    }
}
