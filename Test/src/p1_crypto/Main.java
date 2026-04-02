package p1_crypto;

public class Main {

    public static void main(String[] args) {

        HotWallet hot   = new HotWallet("HW-001", "Alice", 5000.0, 500.0);
        ColdWallet cold = new ColdWallet("CW-001", "Alice", 20000.0);

        System.out.println("=== Deposits ===");
        hot.deposit(200.0);
        cold.deposit(500.0);

        System.out.println("\n=== Exceeding daily limit on HotWallet ===");
        hot.withdraw(800.0); // over the 500 daily limit

        System.out.println("\n=== Normal withdrawal on HotWallet ===");
        hot.withdraw(300.0); // within limit

        System.out.println("\n=== Withdrawing from locked ColdWallet ===");
        cold.withdraw(1000.0); // blocked — still locked

        System.out.println("\n=== Unlock then withdraw ===");
        cold.unlock();
        cold.withdraw(1000.0); // should succeed now

        System.out.println("\n=== Lock again ===");
        cold.lock();

        System.out.println("\n=== Final wallet states ===");
        System.out.println(hot);
        System.out.println(cold);
    }
}
