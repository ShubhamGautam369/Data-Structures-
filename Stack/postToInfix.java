package Stack;
import java.util.Stack;
public class postToInfix {
    public static void main(String[] args) {
        String str = "953+4*6/-";
        Stack<String> val = new Stack<>();
        for (int index = 0; index < str.length(); index++) {
            char ch = str.charAt(index);
            int ascii = (int)ch;
            if (ascii>=48 && ascii<=57) {
                val.push(ch+"");
            }
            else{
                String v2 = val.pop();
                String v1 = val.pop();
                char op = ch;
                String t = "(" + v1 + op + v2 + ")";
                val.push(t);
            }
        }
        System.out.println(val.peek());
    }
}
