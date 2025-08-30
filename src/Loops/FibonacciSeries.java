package Loops;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        int number,firstTerm=0,secondTerm=1,nextTerm;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the nth term:");
        number=scanner.nextInt();
        System.out.println("Fibonacci Series:");
        for(int i=0;i<number;i++){
            System.out.print(firstTerm+", ");
            nextTerm=firstTerm+secondTerm;
            firstTerm=secondTerm;
            secondTerm=nextTerm;
        }
    }
}
