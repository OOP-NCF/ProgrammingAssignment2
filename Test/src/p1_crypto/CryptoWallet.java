// Abstract parent class for all wallet types
package p1_crypto;

public abstract class CryptoWallet {

    private String walletId;
    private String ownerName;
    private double balance;

    public CryptoWallet(String walletId, String ownerName, double balance) {
        this.walletId  = walletId;
        this.ownerName = ownerName;
        this.balance   = balance;
    }

    // Concrete method shared by all wallets
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " to " + walletId
                + ". New balance: $" + balance);
    }

    // Each subclass decides its own withdrawal rules
    public abstract void withdraw(double amount);

    // Getters so subclasses can read balance without exposing the field directly
    public double getBalance() {
        return balance;
    }

    public String getWalletId() {
        return walletId;
    }

    // Protected setter so subclasses can update balance after a valid withdrawal
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Wallet[" + walletId + " | Owner: " + ownerName
                + " | Balance: $" + balance + "]";
    }
}
