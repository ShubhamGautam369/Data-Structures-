import java.util.Scanner;
public class changeOddPosition {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the string : ");
       String s = sc.nextLine();
        int n = s.length();
         for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int a = (int)ch -97;
            if(i%2!=0){
               System.out.print("#");
            }
            else{
                System.out.print(ch);
            }
         }
        
    }
}
