abstract class Person {
    String name;
    int age;
    String color;

    public Person(String name, int age, String color)  {
        this.name = name;
        this.age  = age;
        this.color = color;
    }

    abstract void displayDetails();

    public double computeValue(double factor) {
        return factor * age;
    }
}
