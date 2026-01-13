package Qn2;

public class BikeDelivery extends DeliveryPartner{
    public BikeDelivery(int partnerId, String name, double basePay)
    {
        super(partnerId, name, basePay);
    }
    
    @Override
    public double calculatePayment()
    {
        return super.calculatePayment() + 300;
    }
    
    @Override
    public double calculatePayment(int extraOrders)
    {
        return super.calculatePayment() + (extraOrders * 20);
    }
    
    @Override
    public String toString()
    {
        return super.toString() + ", Total Payment: " + calculatePayment();
    }
}