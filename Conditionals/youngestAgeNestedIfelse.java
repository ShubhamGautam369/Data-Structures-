package Conditionals;
import java.util.Scanner;
public class youngestAgeNestedIfelse {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Age of Ram : ");
        int Ram = sc.nextInt();
        System.out.print("Age of Shyam : ");
        int Shyam = sc.nextInt();
        System.out.print("Age of Ajay : ");
        int Ajay = sc.nextInt();

        if(Ram < Shyam){
            if(Ram < Ajay)
            System.out.println("Ram is youngest.");
            
            else System.out.println("Ajay is youngest.");
        }
        else{
            if(Shyam < Ram)
            System.out.println("Shyam is youngest.");

            else System.out.println("Ajay is youngest.");
        }
    }
}