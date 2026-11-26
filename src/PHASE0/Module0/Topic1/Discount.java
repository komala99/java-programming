package PHASE0.Module0.Topic1;

public class Discount {
    public static void main(String[] args){
        int price = 1500;
        double discountRate = 20.0/100;
        double discount=price*discountRate;
        System.out.println(discountRate);
        System.out.println(discount);
        double finalPrice=price-discount;
        System.out.println(finalPrice);


    }
}
