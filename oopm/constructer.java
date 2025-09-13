public class constructer {
    public static void main(String[] args) {
        // constClass s = new constClass("Shubham", 94, 82.2);
        // System.out.println(s.name);
        // System.out.println(s.roll);
        // System.out.println(s.percent);

        // // static keyword wala hai
        // constClass s1 = new constClass("Shubham", 94, 82.2);
        // System.out.println(s1.numberOfStudent);
        // constClass s2 = new constClass("Sonam", 95, 80.2);
        // System.out.println(s2.numberOfStudent);
        // constClass s3 = new constClass("Sakshi", 96, 92.2);
        // System.out.println(s3.numberOfStudent);

        // static function     
        
        system.out.println(constClass.getNumberOfStudent());
        constClass s1 = new constClass("Shubham", 94, 82.2);
        System.out.println(s1.getNumberOfStudent());

    }

}
