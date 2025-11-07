package day8;

public class TestReview {
    // STRING
    public static String frontAgain(String str) {
        return "" + str.substring(0,2).equals(str.substring(str.length()-1));
    }

    public static String withoutEnds(String str) {
        return str.substring(1,str.length()-1);
    }

    public static String middleThree(String str) {
        return str.substring((int)(str.length()/2)-1, (int)(str.length()/2)+2);
    }

    public static String firstHalf(String str) {
        return str.substring(0, str.length()/2);
    }

    public static String lastThree(String str) {
        return str.substring(str.length()-3);
    }

    public static int alphaCompare(String a, String b) {
        return a.compareTo(b);
    }

    public static String useSubString(String str, int from, int to) {
        return str.substring(from, to);
    }

    // MATH

    public static double distanceFromOrigin(double x, double y) {
        return Math.sqrt(Math.pow(x, 2)+Math.pow(y, 2));
    }

    public static double lineSegmentLength(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2-x1, 2)+Math.pow(y2-y1, 2));
    }

    public static double randomPointDistance(double max) {
        double randX = Math.random() * max - 1;
        double randY = Math.random() * max - 1;
        System.out.println(randX);
        System.out.println(randY);
        return Math.sqrt(Math.pow(randX, 2)+Math.pow(randY, 2));
    }

    public static double randomDifference(double range) {
        double randNum1 = Math.random() * range - 1;
        double randNum2 = Math.random() * range - 1;
        return Math.abs((randNum1-randNum2));
    }

    public static double randomLargerHypotneuse(double limit) {
        double t1leg1 = Math.random() * limit - 1;
        double t1leg2 = Math.random() * limit - 1;
        double t2leg1 = Math.random() * limit - 1;
        double t2leg2 = Math.random() * limit - 1;
        double hyp1 = Math.sqrt(Math.pow(t1leg1, 2)+Math.pow(t1leg2, 2));
        double hyp2 = Math.sqrt(Math.pow(t2leg1, 2)+Math.pow(t2leg2, 2));

        return (hyp1 > hyp2) ? hyp1 : hyp2;
    }

    public static int randomNumberGenerator (int upper, int lower) {
        int random = (int)(Math.random() * (upper - lower + 1)) + lower;
        return random;
    }

    public static int randomEvenNum (int upper, int lower) {
        int random = (int)((Math.random() * (upper - lower) / 2 + 1)) * 2 + lower;
        return random;
    }

    public static double randDouble (double upper, double lower) {
        double random = Math.random() * (upper - lower + 1) + lower;
        return random;
    }

    // Main

    public static void main(String[] args) {
        // for (int i = 0; i < 100; i++) {
        //     System.out.println(randomNumberGenerator(25, 10));
        // }

        // for (int i = 0; i < 50; i++) {
        //     System.out.println(randomEvenNum(40, 20));
        // }

        // for (int i = 0; i < 1000; i++) {
        //     System.out.println(randDouble(5.0, 10.0));
        // }
    }
}