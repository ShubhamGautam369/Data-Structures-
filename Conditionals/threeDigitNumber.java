package Conditionals;
import java.util.Scanner;
public class threeDigitNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        if(n>99 && n<1000) System.out.println("Three digit number");       
        else if(n<-99 && n>-1000) System.out.println("Three digit number");
        else  System.out.println("Number is not a three digit ");

    }
}
