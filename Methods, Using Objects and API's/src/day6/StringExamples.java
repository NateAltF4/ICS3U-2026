package day6;

public class StringExamples {
    public static void main(String[] args) {
        // String s1 = new String("Hello");
        // String s2 = new String("Hello");
        // String s3 = "Hello";
        // String s4 = "Hello";

        // System.out.println(s1==s2);
        // System.out.println(s1==s3);
        // System.out.println(s3==s4);

        String mystery = "awieudbgia;n";
        int length = mystery.length();
        
        System.out.println(mystery.substring(length-1, length));
        System.out.println(mystery.substring(length-1));      
        
        
    }
}
