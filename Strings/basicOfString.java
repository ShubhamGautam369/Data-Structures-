public class basicOfString {
    public static void main(String[] args) {
        String s = "Raghav Garg";
        System.out.println(s.indexOf("g"));
        System.out.println(s.lastIndexOf("a"));


        String a = "abc";
        String b = "dbc";
        System.out.println(a.compareTo(b));

        String c = "Physics wallah Skills";
        System.out.println(c.contains(" Skil"));
        System.out.println(c.startsWith("Phy"));
        System.out.println(c.endsWith("ills"));
    }
}