import java.util.Scanner;
public class nthStairPath{ 
    // public static int stair(int n){// jab 1 & 2 jump rahe
    //     if(n<=2) return n;
    //     return stair(n-1) + stair(n-2) ;
    // }

    public static int stair(int n){// jab 1 & 2 & 3 jump rahe
        if (n == 0) return 1;
        else if (n < 0) return 0;
        return stair(n-1) + stair(n-2) + stair(n-3);
    }

    // public static int stair(int n){// jab 1 & 3 jump rahe home work tha
        
    //     if(n==0) return 1;
    //     if(n<0) return 0;
    //     return stair(n-1) + stair(n-3) ;
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of number : ");
        int n = sc.nextInt();
        System.out.println(stair(n));
    }
}
