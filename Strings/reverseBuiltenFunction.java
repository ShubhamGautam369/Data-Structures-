import java.util.Scanner;
public class reverseBuiltenFunction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a input : ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        sb.reverse();
        System.out.println(sb);

    }
}