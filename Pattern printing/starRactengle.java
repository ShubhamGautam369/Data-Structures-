import java.util.Scanner;

public class starRactengle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a rows & coulams : ");
        int n = sc.nextInt();//coulam internal loop me rahega
        int m = sc.nextInt();//rows ye external loop me rahega

        for(int i=1;i<=m;i++){
            for (int j = 1; j <=n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
