class BankAccount {
    private int balance = 1000;

    public synchronized void withdraw(int amount, String user) {
        System.out.println(user + " próbuje wypłacić: " + amount);

        if (balance >= amount) {
            System.out.println(user + " ma wystarczające środki.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            balance -= amount;
            System.out.println(user + " wypłacił " + amount + ". Pozostało: " + balance);
        } else {
            System.out.println(user + " - brak środków! Stan konta: " + balance);
        }
    }
}