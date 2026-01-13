package Qn2;

public class DeliveryPartner{
    private int partnerId;
    private String name;
    private double basePay;
    
    public DeliveryPartner(int partnerId, String name, double basePay)
    {
        this.partnerId = partnerId;
        this.name = name;
        this.basePay = basePay;
    }
    
    public void setPartnerId(int newpartnerId)
    {
        this.partnerId = newpartnerId;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public int getId()
    {
        return this.partnerId;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setBasePay(double basePay)
    {
        this.basePay = basePay;
    }
    
    public double getBasePay()
    {
        return this.basePay;
    }
    
    @Override
    public String toString()
    {
        return "Partner ID: " + this.partnerId + ", Name: " + this.name + ", BasePay: " + this.basePay;
    }
    
    public double calculatePayment()
    {
        return this.basePay;
    }
    
    public double calculatePayment(int extraOrders)
    {
        return this.basePay + (extraOrders * 30);
    }
}