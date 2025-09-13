 package Conditionals;
import java.util.Scanner;
public class evenOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        //  by if else
        if(n%2==0)  System.out.println("Even");
        else  System.out.println("Odd");
        // H.W. is : The number is divisible by 5
        // if(n%5==0)  System.out.println("Yes,number is divisible by 5 ");
        // else  System.out.println("No, number is not divisible by 5 ");
    }
    
}