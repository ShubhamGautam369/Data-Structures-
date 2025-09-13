package Conditionals;
import java.util.Scanner;

public class greatestThreeNoNestedIfelse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a first number : ");
        int a = sc.nextInt();
        System.out.print("Enter a second number : ");
        int b = sc.nextInt();
        System.out.print("Enter a third number : ");
        int c = sc.nextInt();

        if(a>b){
            if(a>c)  System.out.println(a+" is greatest.");
            else System.out.println(c+" is greatest.");
        }
        else{
            if(b>c)  System.out.println(b+" is greatest.");
            else System.out.println(c+" is gtrestest.");
        }
    }
}