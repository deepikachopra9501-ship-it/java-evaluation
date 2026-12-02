public class LedgerEntry {
    private String customerId;
    private String type;      // EARNED, REDEEMED or ADJUSTED
    private int points;
    private int balanceAfter;

    public LedgerEntry(String customerId, String type, int points, int balanceAfter) {
        this.customerId = customerId;
        this.type = type;
        this.points = points;
        this.balanceAfter = balanceAfter;
    }

    public String getCustomerId() { return customerId; }
    public String getType() { return type; }
    public int getPoints() { return points; }
    public int getBalanceAfter() { return balanceAfter; }

    @Override
    public String toString() {
        return type + " " + points + " points, balance " + balanceAfter;
    }
}