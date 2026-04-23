import java.util.*;

public class Discount {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       System.out.println("please enter the amount"); 
       float amount = in.nextFloat();
       System.out.println("please enter the percent of discount:");
       float discount = in.nextFloat();
       float totalDiscount = amount*(discount/100);
       System.out.println("your total discount is :" + totalDiscount);
       float AmountTopay = amount-totalDiscount;
       System.out.println("your amount to pay is: " + AmountTopay);

    }
}
