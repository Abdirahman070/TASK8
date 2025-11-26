public class Employee extends Person {
    String jobTitle;


    public Employee(String name, int age, String jobTitle) {
        super(name, age);
        this.jobTitle = jobTitle;

    }


    void displayDetails() {
        System.out.println("EMPLOYEE DETAILS");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("---------------------");
    }
}