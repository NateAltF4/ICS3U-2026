package day7;

public class ComparingStrings {
    public static void main(String[] args) {
        String email = "nathan.mcmullen@school.org";
        String fname = email.substring(0, email.indexOf("."));
        String lname = email.substring(email.indexOf(".")+1, email.indexOf("@")); 
        String user1 = fname + "_" + lname;

        int period = email.indexOf(".");
        System.out.println(period);
        System.out.println(user1);

        
    }
}
