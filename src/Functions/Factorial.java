package Functions;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        int number,fact;
        Scanner sc = new Scanner(System.in);
        Factorial factorial=new Factorial();
        System.out.println("Enter number:");
        number=sc.nextInt();
        fact= factorial.factorial(number);
        System.out.println("Factorial: "+fact);
    }
    public int factorial(int num) {
        if (num == 1) {
            return 1;
        } else {
            return num * factorial(num - 1);
        }
    }
}
