public class deleteAndInsert {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abcdef");
        System.out.println(sb);
        sb.deleteCharAt(3);
        System.out.println(sb);
        sb.delete(0, 3);
        System.out.println(sb);
        sb.append("xyz");      
        System.out.println(sb);
        sb.insert(2, "null");
        System.out.print(sb);
    }
}
