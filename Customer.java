public class Customer {
    private String id;
    private String name;
    private int balance;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.balance = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getBalance() { return balance; }

    public void addPoints(int points) {
        balance = balance + points;
    }

    public void deductPoints(int points) {
        balance = balance - points;
    }
}