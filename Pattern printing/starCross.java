import java.util.Scanner;

public class starCross {

        // n is only vailid odd number
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <= n; j++) {

        //         if(i==j || i+j==n+1){
        //             System.out.print("*"+" ");      
        //         }
        //         else {
        //             System.out.print(" "+" ");   
        //         }
        //     }

        //     System.out.println();
        // }

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <= 2*n-1; j++) {

                if(i==j || i+j==2*n)
                {
                    System.out.print("*"+" ");    
                }
                else {
                    System.out.print(" "+" ");
                }
                
            }
            System.out.println();
        }
    }
}
