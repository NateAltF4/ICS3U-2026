package day2;

public class Example1B {
    public static void main(String[] args) {
        int num = 4736;
        int ones = num % 10;
        int tens = num % 100 / 10;
        int hundreds = num % 1000 / 100;
        int thousands = num / 1000;
        System.out.println(ones + tens + hundreds + thousands);
    }
}
