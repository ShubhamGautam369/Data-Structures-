import java.util.Scanner;

public class starTRiangleFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        // first mathed
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <= n; j++) {

        //         if(i+j>n) System.out.print("*"+" ");
        //         else System.out.print(" "+" ");
        //     }
        //     System.out.println();
        // }

        // second and perfect mathed

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <= n-i; j++) {   // space print karega 
                System.out.print(" "+" ");
            
            }
            for (int j = 1; j <= i; j++) { // * print karega
                System.out.print("*"+" ");
                
            }
            System.out.println();
        }
    }
}
