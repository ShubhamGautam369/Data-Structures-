import java.util.Scanner;

public class oddNumbertriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        // // first method
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <= i; j++) {
        //         System.out.print(2*j-1+" ");
        //     }
        //     System.out.println();
        // }

        // //second method  its a bad hebit
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <=2*i-1; j+=2) {
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        // third method
        for (int i = 1; i <=n; i++) {
            int a = 1;
            for (int j = 1; j <= i; j++) {
                System.out.print(a+" ");
                a+=2;
            }
            System.out.println();
        }



    }
}
