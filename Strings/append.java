public class append {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("ABC");
        System.out.println(sb);
        sb.append(35);
        System.out.println(sb);
        sb.append("xyz");
        System.out.println(sb);
        char[] ch = {'a','b','c'};
        sb.append(ch);
        System.out.println(sb);

        // int[] arr = {1,2,3}; //integer array does not work
        // sb.append(arr);
        // System.out.println(sb);// this show his adress

        StringBuilder tb = new StringBuilder("RAM");
        sb.append(tb);
        System.out.println(sb);
        // aur string me ye append ka use nahi hota 
        // usme + ka use hota hai jaise s += "abc";
        // aur stringBuilder me + ka use nahi hota
        
    }
}
