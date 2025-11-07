package day4;

public class PracticeQuestions {
    public static void main(String[] args) {
        int num = 12345;
        int dig1 = num / 10000;
        int dig2 = num % 10000 / 1000;
        int dig3 = num % 1000 / 100;
        int dig4 = num % 100 / 10;
        int dig5 = num % 10;
        int sum = dig1+dig2+dig3+dig4+dig5;
        System.out.println(sum);
    }
}
