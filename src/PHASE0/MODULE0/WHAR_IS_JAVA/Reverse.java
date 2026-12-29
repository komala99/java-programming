package PHASE0.MODULE0.WHAR_IS_JAVA;

public class Reverse {
    public static void main(String[] args){
        int number = 121;
        int original=number;
        int rev=0;
        boolean isPalindrome=false;
        while (number!=0){
            int digit=number%10;
            rev=rev*10+digit;
            number=number/10;


        }
        if(original==rev){
            isPalindrome = true;

        }else {
            isPalindrome = false;
        }
        System.out.println("Original Number: "+original);
        System.out.println("Reversed Number: "+rev);
        System.out.println(isPalindrome);
    }
}
