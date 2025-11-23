abstract class Person {
    String name;
    int age;
    String color;

    public Person(String name, int age, String color)  {
        this.name = name;
        this.age  = age;
        this.color = color;
    }

    

    public double computeValue(double factor) {
        return factor * age;
    }
}
