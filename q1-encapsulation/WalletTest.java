// Terkpetey Ishmael Teye
// ID; 22466192
// question 1
public class WalletTest {

    public static void main(String[] args) {

        
        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("John Mensah", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        
        System.out.println("\n1. Valid Deposit:");
        System.out.println(wallet1.deposit(6000));

        
        System.out.println("\n2. Invalid Deposit:");
        System.out.println(wallet1.deposit(-100));

        
        System.out.println("\n3. Withdrawal with Wrong PIN:");
        System.out.println(wallet1.withdraw(500, "9999"));

        
        System.out.println("\n4. Successful Withdrawal:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        
        System.out.println("\n5. Transfer Between Wallets:");
        System.out.println(wallet1.transfer(wallet2, 500, "1234"));

        
        System.out.println("\n6. Withdrawal Larger Than Balance:");
        System.out.println(wallet1.withdraw(10000, "1234"));

        
        System.out.println("\n7. Withdrawal Exceeding Daily Limit:");
        System.out.println(wallet1.withdraw(4000, "1234"));

        
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        
        System.out.println("\n9. Invalid Phone Number:");

        try {
            new MoMoWallet("Peter", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        
        System.out.println("\n===== TRANSACTION COUNTS =====");

        System.out.println("Ama: " + wallet1.getTransactionCount());
        System.out.println("John: " + wallet2.getTransactionCount());
    }
}