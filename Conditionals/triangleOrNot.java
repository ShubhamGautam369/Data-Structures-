package Conditionals;
import java.util.Scanner;
public class triangleOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 1st side a is : ");
        int a = sc.nextInt();
        System.out.print("Enter a 2st side b is : ");
        int b = sc.nextInt();
        System.out.print("Enter a 3st side c is : ");
        int c = sc.nextInt();

        if((a+b)>c && (b+c)>a && (a+c)>b) System.out.println("Vailed triangle");
        else System.out.println("invailed triangle");
    }
}
