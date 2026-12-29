package PHASE0.MODULE0.WHAR_IS_JAVA;

public class ShoppingCart {
    public static void main(String[] args){
        int product1=250;
        int product2=450;
        int product3=300;
        int discount=100;

        int totalPrice=product1+product2+product3;
        int finalAmount=totalPrice-discount;
        System.out.println("Total payable amount: "+finalAmount);

    }
}
