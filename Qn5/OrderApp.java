package Qn5;

public class OrderApp {
    public static void main(String[] args)
    {
        NormalOrder normalOrder = new NormalOrder(101, "Maria", 1000);
        PremiumOrder premiumOrder = new PremiumOrder(201, "Robert", 3000);

        System.out.println("----- Normal Order -----");
        System.out.println(normalOrder); 
        System.out.println("Final Amount with discount: " + normalOrder.calculateFinalAmount());

        System.out.println("------------------------");

        System.out.println("----- Premium Order -----");
        System.out.println(premiumOrder); 
        System.out.println("Final Amount with extra discount: " + premiumOrder.calculateFinalAmount());
    }
}