package Qn2;

public class CarDelivery extends DeliveryPartner{ 
    public CarDelivery(int partnerId, String name, double basePay)
    {
        super(partnerId, name, basePay);
    }
    
    @Override
    public double calculatePayment(){
        return super.calculatePayment() + 300;
    }
    
    @Override
    public double calculatePayment(int extraOrders){
        return super.calculatePayment() + (extraOrders * 50);
    }
    
    @Override
    public String toString(){
        return super.toString() + ", Total Payment: " + calculatePayment();
    }
    
}