// Print Sum 1 to N (parametrised)
package Recursion;
import java.util.Scanner;
public class printSum1toN {
    public static void sum(int n,int s){
        if(n==0){
            System.out.println(n);
            return;
        }
        sum(n-1, s+n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        sum(n, 0);
    }
}
