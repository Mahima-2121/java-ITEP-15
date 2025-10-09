class Person {
    String name;
    int age;

    // default constructor (age = 18)
    Person(String name) {
        this.name = name;
        this.age = 18;
    }

    // parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // method to display person details
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Rahul");   // age default = 18
        Person p2 = new Person("Anita", 25);

        p1.display();
        p2.display();
    }
}
