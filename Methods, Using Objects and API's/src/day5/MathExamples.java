package day5;

public class MathExamples {
    public static void main(String[] args) {
        // System.out.println(Math.PI);

        // int x = -1;
        // int x2 = 3;
        // int y = 3;
        // int y2 = 7;

        // double len = Math.sqrt(Math.pow(x2-x, 2) + Math.pow(y2-y, 2));
        // System.out.println(len);

        // for (int i = 0; i < 100; i++) {
        //     double randNum = (int)(Math.random()*10) + 1;
        //     System.out.println(randNum);
        // }

        // int lowerBound = 1;
        // int upperBound = 100;
        // for (int i = 0; i < 1000; i++) {
        //     int randNum = (int)(Math.random() * (upperBound - lowerBound+1)) + lowerBound;
        //     System.out.println(randNum);
        // }

        
        
        for (int i = 0; i < 1000; i++) {
            double randInt = (int)(Math.random()*99)+1;
            System.out.println(randInt);
        }

        
    }
}

