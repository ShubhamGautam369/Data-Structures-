import java.util.Scanner;

public class basicHW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        // Q1 number rectangle

        // for (int i = 1; i <= n; i++) {
        // for (int j = 1; j <= n; j++) {

        // System.out.print(i + " ");
        // }
        // System.out.println();
        // }

        // Q2 number reverse triangle
        // for (int i = 1; i <= n; i++) {
        // for (int j = 1; j <= n+1-i; j++) {

        // System.out.print(j + " ");
        // }
        // System.out.println();
        // }

        // Q3 alfabet triangle

        // for (int i = 1; i <= n; i++) {
        // for (int j = 1; j <= i; j++) {

        // System.out.print((char)(j+64) + " ");
        // }
        // System.out.println();
        // }

        // Q4 mixer triangle

        // for (int i = 1; i <= n; i++) {
        // for (int j = 1; j <= i; j++) {
        // if(i%2==0) System.out.print((char)(j+64) + " ");
        // else System.out.print(j + " ");
        // }
        // System.out.println();
        // }

        // Q5 // vertical pyramid

        // for (int i = 1; i <= n; i++) {

        // for (int j = 1; j <= i; j++) {
        // System.out.print("*" + " ");
        // }
        // System.out.println();

        // }
        // n--;
        // for (int i = 1; i <=n; i++) {
        // for (int j = 1; j <= n+1-i ; j++) {
        // System.out.print("*" + " ");
        // }
        // System.out.println();

        // }

        // Q 6

        // for(int i=1;i<=3*n;i++){
        // System.out.print("*"+" ");

        // }
        // System.out.println();
        // for (int i = 1; i <= n; i++) {
        // System.out.print("*" + " ");
        // }
        // System.out.println();

        // for (int i = 1; i <= n; i++) {
        // System.out.print("*" + " ");
        // }
        // System.out.println();

        // for(int i=1;i<=3*n;i++){
        // System.out.print("*"+" ");

        // }
        // System.out.println();

        // Q 7 number pyramid

        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <= n - i; j++) {
        //         System.out.print(" " + " ");

        //     }
        //     for (int j = 1; j <= 2*i-1; j++) {
        //         System.out.print(j + " ");

        //     }
        //     System.out.println();
        // }

       // Q8 alphabet pyramid

        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <=n-i; j++) {
        //         System.out.print(" " + " ");

        //     }
        //     for (int j = 1; j <= 2*i-1; j++) {
        //         System.out.print((char)(j+64) + " ");

        //     }
        //     System.out.println();
        // }

        // Q9 ulta alphabet pyramid

        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print(" " + " ");

        //     }
        //     for (int j = 1; j <= 2*(n-i)-1; j++) {
        //         System.out.print((char)(j+64) + " ");

        //     }
        //     System.out.println();
        // }

        // Q10 star v shap

        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <= 2*n-1; j++) {

        //         if(i==j || i+j==2*n)
        //         {
        //             System.out.print("*"+" ");    
        //         }
        //         else {
        //             System.out.print(" "+" ");
        //         }
                
        //     }
        //     System.out.println();
        // }

        // Q11 star holl daimend

        // for(int i = 1; i<= 2*n-1;i++){
        //     for (int j = 1; j <= 2*n-1; j++) {
                
        //         int a = i ,b = j;
        //         if(i > n) a = 2*n-i;
        //         if(j > n) b = 2*n-j;

        //         if( a+b==n+1)
        //         {
        //             System.out.print("*"+" ");    
        //         }
        //         else {
        //             System.out.print(" "+" ");
        //         }
                
        //     }
        //     System.out.println();

            
        // }

        // Q12 
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) { // space print karega
                System.out.print(" " + " ");

            }
            for (int j = 1; j <= n; j++) { 
                    int a = i, b = j;
                    if(i > n) a = 2*n-i;
                    if(j > n) b = 2*n-j;
                    
                    if(i+j==n+1) System.out.print(i);
                    else System.out.print(" ");

                }

            for (int j = i; j >= n+1; j--) { // star print karega
                int a = i, b = j;
                if(i > n) a = 2*n-i;
                    if(j > n) b = 2*n-j;
                    
                    if(i+j==n+1) System.out.print(i);
                    else System.out.print(" ");

            }
            System.out.println();
        }

    }

}