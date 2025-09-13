public class concateStrWithItsReverseStr {
    public static void main(String[] args) {
        String str= "Shubham", nstr="";
        char ch;
       
      System.out.print("Original word: ");
      System.out.println("Shubham"); //Example word
       
      for (int i=0; i<str.length(); i++)
      {
        ch= str.charAt(i); //extracts each character
        nstr= ch+nstr; //adds each character in front of the existing string
      }
      System.out.println("Reversed word: "+ nstr);
      System.out.print("Concatenate word is : ");
      System.out.println(str.concat(nstr));
    }
}
