package PHASE0.MODULE0.WHAR_IS_JAVA;

public class DigitCount {
    public static void main(String[] args){
        int number = 12345;
        int count=0;
        while (number!=0){
            int digit=number%10;
            count++;
            number=number/10;
        }
        System.out.println("Number of digits: "+count);
    }
}
