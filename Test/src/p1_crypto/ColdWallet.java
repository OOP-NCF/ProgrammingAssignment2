// Offline wallet — more secure, but must be unlocked before withdrawing
package p1_crypto;

public class ColdWallet extends CryptoWallet {

    private boolean locked;

    public ColdWallet(String walletId, String ownerName, double balance) {
        super(walletId, ownerName, balance);
        this.locked = true; // cold wallets start locked by default
    }

    public void unlock() {
        locked = false;
        System.out.println(getWalletId() + " has been unlocked.");
    }

    public void lock() {
        locked = true;
        System.out.println(getWalletId() + " is now locked.");
    }

    @Override
    public void withdraw(double amount) {
        if (locked) {
            System.out.println("Withdrawal denied on " + getWalletId()
                    + ": wallet is locked. Call unlock() first.");
            return;
        }
        if (amount > getBalance()) {
            System.out.println("Withdrawal denied on " + getWalletId()
                    + ": insufficient funds.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("Withdrew $" + amount + " from cold wallet "
                + getWalletId() + ". Remaining: $" + getBalance());
    }
}
