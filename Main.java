interface paymentManager{
    void pay();
} 
 class MobliePay implements paymentManager{
    public void pay(){
        System.out.println("Payment using mobile");
    
    }


}
 class internetPay implements paymentManager{
    public void pay(){
        System.out.println("Payment using mobile");
    
    }

}

class PaymentProcessor {

    void processPayment(paymentManager obj) {
        obj.pay();
    }
}
public class Main{
    public static void main(String[]args){
        paymentManager pm = new MobliePay();
        pm.pay();
    }

}