public class stringTreversing {
    public static void skip(int i,String s,String ans){
        if(i==s.length()) {
            System.out.println(ans);
            return;
        }
        if(s.charAt(i)!='a') {
            skip(i, s, ans+s.charAt(i));
        }
    }
    public static void main(String[] args) {
        String s = "Shubham Gautam";
        skip(0,s,"");

    }
}