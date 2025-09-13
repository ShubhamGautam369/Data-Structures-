import java.util.Scanner;

public class toggle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a input : ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        int n = sb.length();
        
        for (int i = 0; i < n; i++) {
            char ch = sb.charAt(i);
            int ascii = (int)ch;
            if(ascii>=65 && ascii<=90){ // capital
                ascii += 32;
            }
            else if (ascii>=97 && ascii<=122) { // small
                ascii -= 32;
            }
            ch = (char)ascii;
            sb.setCharAt(i, ch);
        }
        System.out.println(sb);
    }
}