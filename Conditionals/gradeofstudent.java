package Conditionals;
import java.util.Scanner;

public class gradeofstudent{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        if(n>=81) System.out.println("Very Good");
        else if(n>=61) System.out.print("Good");
        else if(n>=41) System.out.print("Averagr");
        else System.out.print("Fail");

    }
}