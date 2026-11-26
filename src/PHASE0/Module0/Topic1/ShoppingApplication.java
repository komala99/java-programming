package PHASE0.Module0.Topic1;

public class ShoppingApplication {
    public static void main(String[] args){
        //Problem 6: A shopping application has three products.
        // Develop the logic to calculate:
        //first calculate total price[add 3 products price]
        //apply 10% discount
        //calculate final amount
        //apply gst on discounted amount
        //final payable amount

        int totalPrice;
        double discountedPrice;
        double  discountRate=10.0/100;
        double discount;
        double gst;
        double finalAmount;

        int p1=200;
        int p2=300;
        int p3=500;

        totalPrice=p1+p2+p3;

        //Discount = Total Price × Discount Percentage / 100
        discount=totalPrice*discountRate;

        //Discounted price = Total price − Discount.
        discountedPrice=totalPrice- discount;

        //gst = discountedPrice * 18.0 / 100;
        gst=discountedPrice*18.0/100;

       //Final Amount = Discounted Price + GST
        finalAmount=discountedPrice+gst;

        System.out.println(totalPrice);
        System.out.println(discountedPrice);

        System.out.println(finalAmount);








    }
}
