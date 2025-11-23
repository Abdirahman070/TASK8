public class Player extends Person{
    String sport;
    String position;

    public Player(String name, int age, String sport) {
        super(name, age);
        this.sport = sport;
    }

    @Override
    void displayDetails() {
        System.out.println("PLAYER DETAILS");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sport: " + sport);
        System.out.println("---------------------");
    }
}
