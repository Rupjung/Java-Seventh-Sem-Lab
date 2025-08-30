package Oop;

public class SalaryCalculation {
    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee=new FullTimeEmployee(1,"Rupjung",45000,5000);
        fullTimeEmployee.calculateSalary();
        PartTimeEmployee partTimeEmployee=new PartTimeEmployee(2,"Rishi",100,100);
        partTimeEmployee.calculateSalary();
        System.out.println("Full Time Employee Detail:");
        fullTimeEmployee.displayDetails();
        System.out.println("Part Time Employee Detail:");
        partTimeEmployee.displayDetails();
    }
}
