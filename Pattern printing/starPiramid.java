import java.util.Scanner;

public class starPiramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        
        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <= n - i; j++) { // space print karega
        //         System.out.print(" " + " ");

        //     }
        //     for (int j = 1; j <= 2*i-1; j++) { // star print karega
        //         System.out.print("*" + " ");

        //     }
        //     System.out.println();
        // }

        // second mathod without using math & using vairable

        int nsp = n-1;
        int nst = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nsp; j++) { // space print karega
                System.out.print(" " + " ");

            }
            for (int j = 1; j <= nst; j++) { // star print karega
                System.out.print("*" + " ");

            }
            System.out.println();
            nsp--;
            nst+=2;
        }
    }
}