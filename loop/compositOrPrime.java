import java.util.Scanner;

public class compositOrPrime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int x = 0; // 0 means prime
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                System.out.println("Composite number : ");
                x = 1; // 1 means comosite
                break;
            }
        }
        if(n==1) System.out.println("Neither prime nor Composite ");
       else if(x==0) System.out.println("Prime number");
    }
}