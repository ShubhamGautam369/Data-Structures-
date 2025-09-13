import java.util.Scanner;
public class intputNameAndRolleNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a row and coulams : ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int [][] arr = new int[m][n];

        // as a input
        System.out.print("Enter a input numbers : ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] =  sc.nextInt();
            }
        }
        // as a output printing

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}