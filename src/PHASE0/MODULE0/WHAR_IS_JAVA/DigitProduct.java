package PHASE0.MODULE0.WHAR_IS_JAVA;

public class DigitProduct {
    public static void main(String[] args){
        int number = 123;
        int product=1;
        while (number!=0){
            int digit=number%10;
            product*=digit;
            number=number/10;

        }
        System.out.println("Product: "+product);
    }
}
