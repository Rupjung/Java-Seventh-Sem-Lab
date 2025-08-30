package Oop;

public class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double ratePerHour;

    public PartTimeEmployee(long id, String name,int hoursWorked,double ratePerHour) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }
    @Override
    public void calculateSalary() {
        salary=hoursWorked*ratePerHour;
    }
}
