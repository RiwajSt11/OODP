package workshop5;

interface Payment {
    void transferAmount(double amount);
}

class CreditCardPayment implements Payment {
    public void transferAmount(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class PayPalPayment implements Payment {
    public void transferAmount(double amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}

class Esewa implements Payment {
    public void transferAmount(double amount) {
        System.out.println("Paid " + amount + " using Esewa");
    }
}

class Khalti implements Payment {
    public void transferAmount(double amount) {
        System.out.println("Paid " + amount + " using Khalti");
    }
}

class PaymentService {
    private Payment payment;

    public PaymentService(Payment payment) {
        this.payment = payment;
    }

    public void makePayment(double amount) {
        payment.transferAmount(amount);
    }
}

public class Task5 {
    public static void main(String[] args) {

        PaymentService p1 =
            new PaymentService(new CreditCardPayment());
        p1.makePayment(1000);

        PaymentService p2 =
            new PaymentService(new PayPalPayment());
        p2.makePayment(2000);

        PaymentService p3 =
            new PaymentService(new Esewa());
        p3.makePayment(1500);

        PaymentService p4 =
            new PaymentService(new Khalti());
        p4.makePayment(500);
    }
}