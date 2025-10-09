/*Problem 1: Payment Gateway System 💳

Create an abstract class Payment with:

amount field

abstract method pay()

concrete method paymentDetails()

Subclasses:

CreditCardPayment

DebitCardPayment

UPIPayment

Create an interface Refundable with processRefund() method.

Only CreditCardPayment and UPIPayment should implement Refundable.

In main class, create different payments and process refund where applicable.*/
interface Refundable {
    String processRefund();
} 

abstract class Payment {
    protected double amount;   // use protected so subclasses can access

    public Payment(double amount) {
        this.amount = amount;
    }

    abstract public void pay();

    public void paymentDetails() {
        System.out.println("Payment of " + amount + " has been processed.");
    }
}

class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid " + amount + " using Credit Card.");
    }

    public String processRefund() {
        return "Your amount " + amount + " is going to be refunded to your Credit Card soon.";
    }
}

class UPIPayment extends Payment implements Refundable {
    public UPIPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid " + amount + " using UPI.");
    }

    public String processRefund() {
        return "Your amount " + amount + " is going to be refunded to your UPI account soon.";
    }
}

class DebitCardPayment extends Payment {
    public DebitCardPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid " + amount + " using Debit Card.");
    }
}

class Test {
    public static void main(String args[]) {
        CreditCardPayment cp = new CreditCardPayment(40000);
        cp.pay();
        System.out.println(cp.processRefund());

        UPIPayment up = new UPIPayment(30000);
        up.pay();
        System.out.println(up.processRefund());

        DebitCardPayment dp = new DebitCardPayment(10000);
        dp.pay();
        dp.paymentDetails();
    }
}
