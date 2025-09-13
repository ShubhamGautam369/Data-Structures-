package Recursion;
import java.util.Scanner;
public class print1toNafterCall {
  public static void print(int n){
        if(n==0) 
        return; // Base case
        print(n-1);//call
        System.out.println(n);//work
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();
        print(n);
    }  
}
