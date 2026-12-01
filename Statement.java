package atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Statement {

    private String type;
    private double amount;
    private double balance;
    private LocalDateTime date;

    public Statement(String type, double amount, double balance) {
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.date = LocalDateTime.now();
    }

    public void display() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Type: " + type);
        System.out.println("Amount: " + amount);
        System.out.println("Balance: " + balance);
        System.out.println("Date: " + date.format(formatter));
        System.out.println("-------------------------");
    }
}