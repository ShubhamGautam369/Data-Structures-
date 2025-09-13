package Conditionals;
import java.util.Scanner;

public class numberOfQuardantXY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value of x : ");
        int x = sc.nextInt();
        System.out.print("Enter a value of y : ");
        int y = sc.nextInt();

        if(x>0 && y>0) System.out.println("("+x+","+y+")"+" is 1st Quardant");
        else if(x<0 && y>0) System.out.println("("+x+","+y+")"+" is 2st Quardant");
        else if(x<0 && y<0) System.out.println("("+x+","+y+")"+" is 3st Quardant");
        else if(x>0 && y<0) System.out.println("("+x+","+y+")"+" is 4st Quardant");
        else if(x>0 || x<0 && y==0) System.out.println("("+x+","+y+")"+" is x- axis");
        else if(x==0 && y>0 || y<0) System.out.println("("+x+","+y+")"+" is y- axis");
        else System.out.println("("+x+","+y+")"+" is at a origin");
    }
    
}
