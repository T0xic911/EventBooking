package payment;

public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            System.out.println("Payment Rejected");
            return false;
        }
        System.out.println("Payment Accepted");
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println(amount + " has been refunded to your account");
    }
}