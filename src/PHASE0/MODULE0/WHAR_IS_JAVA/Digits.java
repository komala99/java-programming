package PHASE0.MODULE0.WHAR_IS_JAVA;

public class Digits {
    public static void main(String[] args){
        int number = 123456;
        int evenCount=0;
        int oddCount=0;
        while (number!=0){
            int digit=number%10;
            if(digit%2==0){
                evenCount++;
            }else {
                oddCount++;
            }
            number=number/10;
        }
        System.out.println("Even digits: "+evenCount);
        System.out.println("Odd digits: "+oddCount);
    }
}
