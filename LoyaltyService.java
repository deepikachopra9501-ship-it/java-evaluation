import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoyaltyService {
    // HashMap: membership ID -> customer
    private Map<String, Customer> customers = new HashMap<>();
    private List<LedgerEntry> ledger = new ArrayList<>();

    // Rule: 1 point for every Rs 10 spent
    private int spendPerPoint = 10;

    // 1. Register a customer with a unique membership ID
    public void registerCustomer(String id, String name) {
        if (customers.containsKey(id)) {
            System.out.println("Error: membership ID already exists");
            return;
        }
        customers.put(id, new Customer(id, name));
        System.out.println("Registered " + name);
    }

    // 2. Record a purchase and add points
    public void recordPurchase(String id, int amount) {
        Customer c = customers.get(id);
        if (c == null) {
            System.out.println("Error: customer not found");
            return;
        }
        int points = amount / spendPerPoint;
        c.addPoints(points);
        ledger.add(new LedgerEntry(id, "EARNED", points, c.getBalance()));
        System.out.println("Earned " + points + " points. Balance: " + c.getBalance());
    }

    // 3. Redeem points (throws exception if balance is not enough)
    public void redeemPoints(String id, int points) throws InsufficientPointsException {
        Customer c = customers.get(id);
        if (c == null) {
            System.out.println("Error: customer not found");
            return;
        }
        if (points > c.getBalance()) {
            throw new InsufficientPointsException(
                "Not enough points. Balance is " + c.getBalance());
        }
        c.deductPoints(points);
        ledger.add(new LedgerEntry(id, "REDEEMED", -points, c.getBalance()));
        System.out.println("Redeemed " + points + " points. Balance: " + c.getBalance());
    }

    // 4. Ledger entry is added in every method above (earned / redeemed)

    // 5. Statement for one customer (lambda + stream)
    public void printStatement(String id) {
        System.out.println("--- Statement for " + id + " ---");
        ledger.stream()
              .filter(e -> e.getCustomerId().equals(id))
              .forEach(e -> System.out.println(e));
    }

    // Activity report (stream)
    public void printReport() {
        int earned = ledger.stream()
                           .filter(e -> e.getType().equals("EARNED"))
                           .mapToInt(e -> e.getPoints())
                           .sum();
        int redeemed = ledger.stream()
                             .filter(e -> e.getType().equals("REDEEMED"))
                             .mapToInt(e -> -e.getPoints())
                             .sum();
        System.out.println("--- Activity Report ---");
        System.out.println("Customers: " + customers.size());
        System.out.println("Total earned: " + earned);
        System.out.println("Total redeemed: " + redeemed);
    }
}