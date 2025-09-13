import java.util.Scanner;
public class stringBuilderBasic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("abc");
        System.out.println(sb);
        StringBuilder a = new StringBuilder();// khali stringBailder
        System.out.println(a); 
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(a.capacity());// khali stringBuilder ki capacity
        StringBuilder b = new StringBuilder(7);// input the capacity
        System.out.println(b.capacity());

        // setCharAt();
        sb.setCharAt(1, 'a');
        System.out.println(sb);

        // StringBuilder - input
        // pahle ek string ko input lo fir use StringBuilder me dal denge
        System.out.print("Enter your input : ");
        String c1 = sc.nextLine();
        StringBuilder c = new StringBuilder(c1);// ya to aiise kar do ya fir
        // StringBuilder c = new StringBuilder(sc.nextLine());// aiise kar do
        System.out.println(c);
        
    }
}
