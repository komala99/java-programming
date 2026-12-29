package PHASE0.MODULE0.WHAR_IS_JAVA;

public class SecondLarge {
    public static void main(String[] args){
       // int number = 99821;
        //int number = 583921;
        int number = 111;
        //int number = 99821;
       // int number = 99821;
        int large=0;
        int second=0;
        boolean foundSecond = false;
        while (number!=0){
            int digit=number%10;
            if(digit>large){
                second=large;
                large=digit;
                foundSecond=true;

            } else if (digit<large&& digit>second) {
                second=digit;
                foundSecond=true;

            }
            number=number/10;
        }
        System.out.println("Largest digit: "+large);

        if (foundSecond) {
            System.out.println("Second largest digit: " + second);
        } else {
            System.out.println("Second largest digit: Not available");
        }
    }
}
