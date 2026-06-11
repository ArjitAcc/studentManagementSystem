package studentManagementSystem.student;

public abstract class Student {
    protected Integer id;
    protected String name;
    
    public String getName() {
        return name;
    }
    public Integer getId() {
        return id;
    }


    protected abstract Integer calculateFee();
    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Fee: " + calculateFee());
    }

}
