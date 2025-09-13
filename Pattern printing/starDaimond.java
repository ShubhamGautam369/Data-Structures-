import java.util.Scanner;

public class starDaimond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        int n = sc.nextInt();

        int nsp = n-1; // nsp mtlb number of space
        int nst = 1;//nst matalab number of star

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=nsp ; j++) {
                System.out.print(" " + " ");
                
            }
            for (int j = 1; j <= nst ; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
            nsp--;
            nst+= 2; 
            
        }

        nsp = 1; // nsp mtlb number of space
        nst -= 4;//nst matalab number of star

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=nsp ; j++) {
                System.out.print(" " + " ");
                
            }
            for (int j = 1; j <= nst ; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
            nsp++;
            nst-= 2; 
            
        }


    }    
}
