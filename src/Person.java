abstract class Person {
    String name;
    int age;

<<<<<<< Updated upstream
    public Person(String name, int age) {
        this.name = name;
        this.age  = age;
=======
    public Person(String name, int age)  {
        this.name = name;
        this.age  = age;

>>>>>>> Stashed changes
    }

    abstract void displayDetails();

    public double computeValue(double factor) {
        return factor * age;
    }
}
