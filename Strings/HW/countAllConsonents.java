import java.util.Scanner;
public class countAllConsonents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String s = sc.nextLine();
        int n = s.length();        
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int a = (int)ch -97;
            if(ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'&&ch!=' '){
                count++;
                System.out.print(ch+" ");
            }
        }
        System.out.println();
        System.out.println("Consonent number is : "+count);
    }
}
