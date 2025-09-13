import java.util.ArrayList;
public class subset{
    static ArrayList<String> arr = new ArrayList<>();
    public static void printSubset(int i,String s,String ans){
        if(i==s.length()){
            arr.add(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubset(i+1, s, ans);//not take
        printSubset(i+1, s, ans + ch);// take
    }
    public static void main(String[] args) {
        String s = "abcd";
        arr = new ArrayList<>();
        printSubset(0,s,"");
        System.out.println(arr);
    }
}