
import java.util.Scanner;

public class inputNTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a nuumber : ");
        double n = sc.nextDouble();

        for(int i=1;i<=n*10;i++){
            if(i%n==0){
                System.out.println(i);
            }
        }
    }
}
