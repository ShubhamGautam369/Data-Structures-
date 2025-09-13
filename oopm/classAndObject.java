public class classAndObject {
    // // creating class
    // public static class student{
    //     String name;
    //     int Rno;
    //     double percent;
    // }
    // public static void change(student s){
    //     s.name = "Prince";

    // }
    public static void main(String[] args) {
        student x = new student();
        x.name = "Shubham";
        // x.Rno = 94;
        x.percent = 82.2;
        System.out.println(x.getRno());
        // change(x);
        // System.out.println(x.name);
        x.setRno(94);
        System.out.println(x.getRno());
    }
}
