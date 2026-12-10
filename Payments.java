package oops;

interface PaymentService{
    void processPayment(double amount);
}

class UPIPayment implements PaymentService{

    @Override
    public void processPayment(double amount) {
        if(amount <= 0){
            System.out.println("Invalid amount");
        }else{
            System.out.println("Processing UPI payment:" +amount);
        }
    }
}
class CardPayment implements PaymentService{

    @Override
    public void processPayment(double amount) {
        if(amount <= 0){
            System.out.println("Invalid amount");
        }else{
            System.out.println("Processing Card payment:" +amount);
        }

    }
}

public class Payments {
    public static void main (String[] args){
        PaymentService upi = new UPIPayment();
        PaymentService card = new CardPayment();

        upi.processPayment(1000);
        card.processPayment(2000);

    }
}
