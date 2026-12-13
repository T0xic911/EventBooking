package refunds;

public class HalfRefundPolicy implements RefundPolicy {
    @Override
    public double calculateRefund(double amountPaid) {
        return amountPaid - (amountPaid * 0.5);
    }
}