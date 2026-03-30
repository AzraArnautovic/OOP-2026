package week5;

public class WeekFiveTest {
    public static void main(String[] args) {
        testBankAccountOne();
    }

    public static void testBankAccountOne() {
        SavingsAccount savings = new SavingsAccount("SA123", "Azra", 1000.0, 0.05);
        savings.deposit(500);
        savings.withdraw(200);
        savings.applyInterest();

        CheckingAccount checking = new CheckingAccount("CA456", "Arnautović", 300.0, 200.0);
        checking.deposit(100);
        checking.withdraw(350); // Should succeed: balance = 400, overdraft limit = 200
        checking.withdraw(100);// Should fail: would exceed overdraft

        // Print account details
        System.out.println(savings);
        System.out.println(checking);

    }
}
