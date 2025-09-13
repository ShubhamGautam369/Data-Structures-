// print all odd numbers b/w two numers a & b
import java.util.Scanner;
public class sumOddNo {
    public static void printSum(int a,int b){
        if (a>b)   return;
        else if(a%2==0){
            printSum(a+1, b);
        }
        else if(a%2!=0){
          System.out.println(a+" ");
          printSum(a+2, b);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        printSum(a,b);
    }
}
