/**
 * Second Exception Handling program demonstrating custom checked and unchecked exceptions,
 * exception propagation with throws, multi-catch, and try-finally cleanup.
 */
public class BankAccountExceptionDemo {

    static class InsufficientFundsException extends Exception {
        private final double shortfall;

        public InsufficientFundsException(String message, double shortfall) {
            super(message);
            this.shortfall = shortfall;
        }

        public double getShortfall() {
            return shortfall;
        }
    }

    static class InvalidAmountException extends RuntimeException {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private final String owner;
        private double balance;

        public BankAccount(String owner, double initialBalance) {
            this.owner = owner;
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new InvalidAmountException("Deposit amount must be positive: " + amount);
            }
            balance += amount;
            System.out.printf("Deposited $%.2f for %s. New balance: $%.2f%n", amount, owner, balance);
        }

        public void withdraw(double amount) throws InsufficientFundsException {
            if (amount <= 0) {
                throw new InvalidAmountException("Withdrawal amount must be positive: " + amount);
            }
            if (amount > balance) {
                throw new InsufficientFundsException(
                    "Cannot withdraw $" + String.format("%.2f", amount) + " from balance $" + String.format("%.2f", balance),
                    amount - balance
                );
            }
            balance -= amount;
            System.out.printf("Withdrew $%.2f for %s. Remaining balance: $%.2f%n", amount, owner, balance);
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Bhushan", 500.00);

        processTransaction(account, 200.00, true);
        processTransaction(account, -50.00, true);
        processTransaction(account, 450.00, false);
        processTransaction(account, 450.00, false);
    }

    private static void processTransaction(BankAccount account, double amount, boolean isDeposit) {
        try {
            if (isDeposit) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }
        } catch (InsufficientFundsException ex) {
            System.out.printf("Transaction declined: %s (short by $%.2f)%n", ex.getMessage(), ex.getShortfall());
        } catch (InvalidAmountException | IllegalStateException ex) {
            System.out.println("Validation error: " + ex.getMessage());
        } finally {
            System.out.printf("  [finally] Current balance snapshot: $%.2f%n", account.getBalance());
        }
    }
}
