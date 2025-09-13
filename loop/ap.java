import java.util.*;
public class ap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a first number of AP : ");
        int a = sc.nextInt();     
        System.out.print("Enter a difrence b/w a1-a2 : ");
        int d = sc.nextInt();    
        System.out.print("Enter a nth turms of AP : ");
        int n = sc.nextInt(); 
        int an = a + (n-1)*d; 

        for(int i=a;i<=an;i+=d){
            System.out.println(i);
        }

    }
}
