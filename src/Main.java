public class Main {
    public static void main(String[] args) {

        Player p = new Player("Abdi", 22, "Football");
        Employee e = new Employee("Ahmed", 30, "Software Developer","night");

        p.displayDetails();
        e.displayDetails();

        System.out.println("Player computed value = " + p.computeValue(5));
        System.out.println("Employee computed value = " + e.computeValue(10));
    }
}