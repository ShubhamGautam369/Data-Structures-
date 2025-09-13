import java.util.Scanner;

public class calculater {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);
        double b = sc.nextDouble();

        if(op == '+') System.out.print(a+b);
        if(op == '-') System.out.print(a-b);
        if(op == '*') System.out.print(a*b);
        if(op == '/') System.out.print(a/b);

    }
}