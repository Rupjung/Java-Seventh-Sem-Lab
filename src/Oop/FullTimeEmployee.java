package Oop;

public class FullTimeEmployee extends Employee{
    private double basic;
    private double bonus;
    public FullTimeEmployee(long id, String name,double basic,double bonus) {
        super(id,name);
        this.basic=basic;
        this.bonus=bonus;
    }

    @Override
    public void calculateSalary() {
        salary=salary+basic+bonus;
    }
}
