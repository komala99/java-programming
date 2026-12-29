package PHASE0.MODULE0.WHAR_IS_JAVA;

public class Sum {
    public static void main(String[] args){
        int number = 12345;
        int lastDigit=number%10;
        int firstDigit=number/10000;
        int sum=lastDigit+firstDigit;
        System.out.println(sum);
    }
}
