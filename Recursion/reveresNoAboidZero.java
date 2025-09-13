import java.util.Scanner;
public class reveresNoAboidZero {
    public static void reversNumber(int n){
        int r;
        while (n>0) {
            r = n%10;
            n /= 10; 
           if (r!=0) {
            System.out.print(r);
 
           }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        reversNumber(n);
    }
}
