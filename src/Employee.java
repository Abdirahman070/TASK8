public class Employee extends Person {
    String jobTitle;
    String shiftworking;

    public Employee(String name, int age, String jobTitle) {
        super(name, age);
        this.jobTitle = jobTitle;
        this.shiftworking = shiftworking;
    }

    @Override
    void displayDetails() {
        System.out.println("EMPLOYEE DETAILS");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("shiftworking"+shiftworking);
        System.out.println("---------------------");
    }
}