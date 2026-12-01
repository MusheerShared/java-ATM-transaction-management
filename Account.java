package atm;
import atm.Statement;
public class Account {

    private String accountNumber;
    private String holderName;
    private String pin;
    private double balance;
    private int attempts;
    private Statement[] statements = new Statement[100];
    private int statementCount = 0;

    Account(String accountNumber, String holderName,
                                 String pin, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean verifyPin(String enteredPin) {

        if (attempts >= 3) {
            System.out.println("Maximum attempts reached. Account is blocked!");
            return false;
        }

        if (pin.equals(enteredPin)) {
            return true;
        }

        attempts++;

        if (attempts >= 3) {
            System.out.println("Maximum attempts reached. Account is blocked!");
        } else {
            System.out.println("Incorrect PIN! " + (3 - attempts) + " attempts left.");
        }

        return false;
    }
    public void deposit(double amount) {

        if (amount <= 0) return;

        balance += amount;

        addStatement("DEPOSIT", amount);
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) return false;

        balance -= amount;

        addStatement("WITHDRAW", amount);

        return true;
    }

    private void addStatement(String type, double amount) {

        if (statementCount < statements.length) {

            statements[statementCount] =
                    new Statement(type, amount, balance);

            statementCount++;
        }
    }

    public void showStatements() {

        if (statementCount == 0) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n====== ACCOUNT STATEMENT ======");

        for (int i = statementCount - 1; i >= 0; i--) {
            statements[i].display();
        }
    }

	public boolean isBlocked() {
		// TODO Auto-generated method stub
		return this.attempts>=3;
	}
}