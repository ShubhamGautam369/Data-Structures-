public class lowerUpperCase {
    public static void main(String[] args) {
        String s = "Shubham Gautam is 19 years old";
        System.out.println(s);
        System.out.println();
        // System.out.println(s.toLowerCase());//isme string change nahi hoti hai
        s = s.toLowerCase(); //isme string change ho jati hai
        System.out.println(s);
        System.out.println();
        System.out.println(s.toUpperCase());
        System.out.println();

        String a = "sdfg";
        String b = "tyjn";

        System.out.println(a.concat(b));

    }
}
