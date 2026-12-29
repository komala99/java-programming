package PHASE0.MODULE0.WHAR_IS_JAVA;

public class LargeDigit {
    public static void main(String[] args){
        int number = 583921;
        int large=0;
        while (number!=0){
            int digit=number%10;
            if(digit>large){
                large=digit;
            }
            number=number/10;
        }
        System.out.println("Largest digit:"+large);
    }
}
