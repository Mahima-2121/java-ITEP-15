/* E-commerce Order System 

Abstract class Order:

orderId, amount

abstract methods processOrder(), cancelOrder()

concrete method orderSummary()

Subclasses:

OnlineOrder

StorePickupOrder

Interface DiscountApplicable with applyDiscount() method.

Only OnlineOrder gets discount.*/
interface DiscountApplicable {
    void applyDiscount();
}
abstract class Order {
     private int orderId ;
     private int amount ;
     private boolean orderStatus ;

     public void grtOr

     public Order (int orderId , int amount){
        this.orderId = orderId ;
        this.amount = amount ; 
     }

     public int getOrderId (){
        return orderId ;
     }
     public int getAmount (){
        return amount ; 
     }

     abstract public void processOrder ();
     abstract public void cancelOrder () ;
     
     public void orderSummary (){
        System.out.println(getOrderId() + "")
     }
}


class OnlineOrder extends Order implements DiscountApplicable {
      
}
Subclasses:

OnlineOrder

StorePickupOrder