public class continueStatment {
    public static void main(String[] args) {

    // // 100 itration
    // for(int i = 1;i<=100;i++){
    //     if(i%2==0) System.out.println(i+" ");
    // }

    // // 50 itration
    // for(int i=1;i<=100;i+=2){

    //      System.out.print(i+" ");

    // }

        for (int i = 1; i <=100; i++) {
            if(i%2==0){
                continue;
            }
            System.out.print(i+" ");
        }
    }
}
