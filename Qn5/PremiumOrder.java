package Qn5;

public class PremiumOrder extends Order{
    public PremiumOrder(int orderId, String customerName, double amount)
    {
        super(orderId, customerName, amount);
    }

    @Override
    public double calculateFinalAmount()
    {
        double baseAmount = super.calculateFinalAmount();
        return baseAmount - (baseAmount * 0.12); 
    }

    public double calculateFinalAmount(double extraDiscount)
    {
        return calculateFinalAmount() - extraDiscount;
    }

    @Override
    public String toString()
    {
        return super.toString() + ", Final Amount: " + calculateFinalAmount();
    }
}