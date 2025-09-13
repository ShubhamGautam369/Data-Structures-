import java.util.Scanner;

public class simpleintrest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount : ");
        double p = sc.nextDouble();
        System.out.print("Enter rat of intrest : ");
        double r = sc.nextDouble();
        System.out.print("Enter time (in year) : ");
        double t = sc.nextDouble();
        
        double si = p*r*t/100;

        System.out.println(si);
    }
}