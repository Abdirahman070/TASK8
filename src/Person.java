abstract class Person {
    String name;
    int age;
    String color;

    public Person(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    abstract void displayDetails();

    public double computeValue(double factor) {
        return factor * age;
    }
}
