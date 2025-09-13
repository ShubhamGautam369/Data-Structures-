package Conditionals;

import java.util.Scanner;

public class profitOrLoss {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a selling price :");
        int sp = sc.nextInt();
        System.out.print("Enter a cost price :");
        int cp = sc.nextInt();

        if(sp>cp) System.out.println("Profit is : "+(sp-cp));
        else if (sp<cp) System.out.println("Loss is : "+(cp-sp));
        else System.out.println("No profit No loss");
    }    
}
