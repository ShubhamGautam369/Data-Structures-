import java.util.Scanner;
public class numberBridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        for(int i=1;i<=2*n-1;i++){
            System.out.print(i+" ");
        }
        System.out.println();
        n--;
        for (int i = 1; i <=n; i++) {
            int a = 1;
            for (int j = 1; j <= n+1-i; j++) {   //star print karega
                System.out.print(a++ +" ");
            
            }
            for (int j = 1; j <=2*i-1; j++) { // space print karega 
                System.out.print(" "+" ");
                a++;
                
            }
            for (int j = 5; j <= n+5-i; j++) {   //star print karega
                System.out.print(a++ +" ");
            }
            System.out.println();
        }
    }
}
