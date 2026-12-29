package PHASE0.MODULE0.WHAR_IS_JAVA;

public class ReverseOfNumber {
    public static void main(String[] args){
        int number = 47;
        while (number!=0){
            int digit=number%10;
            System.out.print(digit);
            number=number/10;
        }

    }
}
