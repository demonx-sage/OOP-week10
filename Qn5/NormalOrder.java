package Qn5;

public class NormalOrder extends Order{
    public NormalOrder(int orderId, String customerName, double amount)
    {
        super(orderId, customerName, amount);
    }

    @Override
    public double calculateFinalAmount()
    {
        double baseAmount = super.calculateFinalAmount();
        return baseAmount + (baseAmount * 0.04); 
    }

    public double calculateFinalAmount(double discountAmount)
    {
        return calculateFinalAmount() - discountAmount; 
    }

    @Override
    public String toString()
    {
        return super.toString() + ", Final Amount: " + calculateFinalAmount();
    }
}