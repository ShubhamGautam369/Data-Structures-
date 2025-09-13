import java.util.Scanner;

public class gp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a nth number : ");
        int n = sc.nextInt();
        System.out.print("Enter a first number of gp : ");
        int a = sc.nextInt();
        System.out.print("Enter a difrance :");
        int d = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(a+",");
            a *= d;
        }
    }
}