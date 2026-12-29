package PHASE0.MODULE0.WHAR_IS_JAVA;

public class DigitExample {
    public static void main(String[] args){
       // int number = 105203;
       int number=678;
        boolean isContain=false;
        while (number!=0){
            int digit=number%10;
            if(digit==0){
                isContain=true;
                break;
            }
            number=number/10;
        }
        if(isContain){
            System.out.println("Number contains zero");
        }else{
            System.out.println("Number does not contain zero");
        }
    }
}
