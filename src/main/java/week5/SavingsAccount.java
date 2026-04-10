package week5;

public class SavingsAccount extends BankAccount {
    private double interestRate;


    public SavingsAccount (String accountNumber, String ownerName, double balance, double interestRate){
        super(accountNumber, ownerName, balance );
        this.interestRate = interestRate;
    }


    public double getInterestRate() {
        return interestRate;
    }

    public void applyInterest(){
        double interest = getBalance() * interestRate;
        deposit(interest);
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "accountNumber='" + getAccountNumber() + '\'' +
                ", ownerName='" + getOwnerName() + '\'' +
                ", balance=" + getBalance() +
                ", interestRate=" + interestRate +
                '}';
    }
}

