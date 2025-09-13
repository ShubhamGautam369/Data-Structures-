public class stringPalimdromOrNot {
    public static boolean isPalindrome(String str){
        String rev = "";
        boolean ans = false;
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        if (str.equals(rev)) {
            ans = true;
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "amma";
        int n = s.length();
        s = s.toUpperCase();
        if(isPalindrome(s)){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}
