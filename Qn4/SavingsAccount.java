package Qn4;

public class SavingsAccount extends Account{
    public SavingsAccount(int accountNo, String holderName, double balance)
    {
        super(accountNo, holderName, balance);
    }

    @Override
    public double calculateInterest()
    {
        double baseInterest = super.calculateInterest();
        return baseInterest + (getBalance() * 0.04); 
    }
   
    public double calculateInterest(double rate)
    {
        return getBalance() * rate;
    }
}