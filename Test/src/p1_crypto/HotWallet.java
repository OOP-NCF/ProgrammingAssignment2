// Connected wallet — fast transactions but capped by a daily limit
package p1_crypto;

public class HotWallet extends CryptoWallet {

    private double dailyLimit;

    public HotWallet(String walletId, String ownerName,
                     double balance, double dailyLimit) {
        super(walletId, ownerName, balance);
        this.dailyLimit = dailyLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > dailyLimit) {
            System.out.println("Withdrawal denied on " + getWalletId()
                    + ": $" + amount + " exceeds daily limit of $" + dailyLimit);
            return;
        }
        if (amount > getBalance()) {
            System.out.println("Withdrawal denied on " + getWalletId()
                    + ": insufficient funds.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("Withdrew $" + amount + " from hot wallet "
                + getWalletId() + ". Remaining: $" + getBalance());
    }
}
