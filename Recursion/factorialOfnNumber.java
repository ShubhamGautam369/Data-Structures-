package Recursion;
import java.util.Scanner;
public class factorialOfnNumber {
    public static int fact(int n){
        if(n==1 || n==0) return 1; // Base case
        return n * fact(n-1);// call
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();
        System.out.println(fact(n));

    }

}
