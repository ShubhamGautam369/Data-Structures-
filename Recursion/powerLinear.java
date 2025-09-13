import java.util.Scanner;
public class powerLinear {
    // it is slow as a time complexcity 
    // public static int power(int n,int p){ // TC = O(b)
    //     if(n==0 && p==0){
    //         System.out.println("Not define");
    //     return -1;
    //     }
    //     else if(p == 0) return 1;
    //     return n*power(n, p-1);
    //}
    //  it is fast as a time complexcity 
    public static int power2(int n,int p){ // TC = O(log b)
        if(p == 0) return 1;
        int ans = power2(n, p/2);
        if(p%2==0) return ans*ans;
        else return ans*ans*n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of number : ");
        int n = sc.nextInt();
        System.out.print("Enter the value of power : ");
        int p = sc.nextInt();
        System.out.println(n+" raised to the power "+p+" is "+power2(n,p));
    }
}
