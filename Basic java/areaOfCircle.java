import java.util.Scanner;

public class areaOfCircle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of a circle : ");
        double r = sc.nextDouble();
        double a = 3.1415*r*r;
        System.out.println("Area of circle : "+a);
    }
}