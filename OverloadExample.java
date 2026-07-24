class OverloadExample {

    // Static variable
    static int count;

    // 🔸 Constructor Overloading
    OverloadExample() {
        System.out.println("Default Constructor called");
    }

    OverloadExample(int a) {
        count = a;
        System.out.println("Parameterized Constructor called with a = " + a);
    }

    // 🔸 Static Method Overloading
    static void display() {
        System.out.println("Static Method with no arguments");
    }

    static void display(int x) {
        System.out.println("Static Method with int argument: " + x);
    }

    // 🔸 Instance Method Overloading
    void show() {
        System.out.println("Instance Method with no arguments");
    }

    void show(String msg) {
        System.out.println("Instance Method with String argument: " + msg);
    }

    // 🔸 Main Method
    public static void main(String[] args) {

        // Constructor Overloading
        OverloadExample obj1 = new OverloadExample();
        OverloadExample obj2 = new OverloadExample(10);

        // Static Method Overloading
        display();
        display(100);

        // Instance Method Overloading
        obj1.show();
        obj1.show("Hello Java!");
    }
}