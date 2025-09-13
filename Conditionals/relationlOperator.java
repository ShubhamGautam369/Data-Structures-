package Conditionals;
import java.util.Scanner;
public class relationlOperator {
public static void main(String args[]) 
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first integer:");
        int a = sc.nextInt();
        System.out.print("Enter second integer:");
        int b = sc.nextInt();
        System.out.println("a == b : " + (a == b) );
        System.out.println("a != b : " + (a != b) );
        System.out.println("a > b : " + (a > b) );
        System.out.println("a < b : " + (a < b) );
        System.out.println("b >= a : " + (b >= a) );
        System.out.println("b <= a : " + (b <= a) );
    }
} 
    

