package payment;

public class WalletPayment implements Payable, Refundable {
    private double balance;

    public WalletPayment(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be lower than 0");
        }
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance < amount) {
            System.out.println("You don't have enough balance");
            return false;
        }
        System.out.println("Payment Accepted");
        balance -= amount;
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println(amount + " has been added to your balance");
        balance += amount;
        System.out.println("Your new balance is : " + balance);
    }

}