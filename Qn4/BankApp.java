package Qn4;

public class BankApp {
    public static void main(String[] args)
    {
        SavingsAccount SA = new SavingsAccount(200, "Tom", 40000);
        CurrentAccount CA = new CurrentAccount(300, "Harry", 20000);
        
        System.out.println("Savings Account: ");
        System.out.println(SA);
        System.out.println("Savings Interest: " + SA.calculateInterest());
        System.out.println("Savings Interest at 5%: " + SA.calculateInterest(0.05));

        System.out.println("--------------------------------");
        
        System.out.println("Current Account: ");
        System.out.println(CA);
        System.out.println("Current Interest: " + CA.calculateInterest());
        System.out.println("Current Interest at 4%: " + CA.calculateInterest(0.04));
    }
}