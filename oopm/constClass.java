public class constClass {
    public String name;
    public int roll;
    double percent;

    // // using this keyword
    // public constClass(String name ,int roll,double percent){
    //     this.name = name;
    //     this.roll = roll;
    //     this.percent = percent;
    // }

    // // using static keyword
    //   static int numberOfStudent;

    // // create static keyword
    // public constClass(String name ,int roll,double percent){
    //     this.name = name;
    //     this.roll = roll;
    //     this.percent = percent;
    //     numberOfStudent++;
    // }

    // create static function
    private static int numberOfStudent;

    public constClass(String name ,int roll,double percent){
        this.name = name;
        this.roll = roll;
        this.percent = percent;
        numberOfStudent++;
    }
    public static int getNumberOfStudent(){
        return numberOfStudent;
    }

}
