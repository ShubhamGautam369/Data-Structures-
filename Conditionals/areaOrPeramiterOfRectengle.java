
import java.util.Scanner;

public class areaOrPeramiterOfRectengle {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a length of rectengle : ");
        double l = sc.nextDouble();
        System.out.print("Enter a breadth of rectengle : ");
        double b = sc.nextDouble();

        
        double area = l*b;
        System.out.print("Area of rectengle is : "+area);
        double peramiter = 2*(l+b);
        System.out.print("peramiter of rectengle is : "+peramiter);

    }
    
}
