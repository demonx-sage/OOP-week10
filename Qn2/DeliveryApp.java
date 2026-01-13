package Qn2;

public class DeliveryApp{
    public static void main(String[] args){
        
        BikeDelivery b1 = new BikeDelivery(123, "Jonas", 5000);
        CarDelivery c1 = new CarDelivery(456, "Sai", 9000);
        
        System.out.println("===Bike===");
        System.out.println(b1);
        System.out.println("Total payment with extra order: " + b1.calculatePayment(4));
        System.out.println("===Car===");
        System.out.println(c1);
        System.out.println("Total payment with extra order: " + c1.calculatePayment(5));
    }
}