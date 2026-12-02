public class Main {
    public static void main(String[] args) {
        LoyaltyService service = new LoyaltyService();

        service.registerCustomer("C101", "Deepika");
        service.registerCustomer("C101", "Someone Else");   // duplicate ID

        service.recordPurchase("C101", 1250);
        service.recordPurchase("C101", 800);

        try {
            service.redeemPoints("C101", 100);
            service.redeemPoints("C101", 5000);   // too many points
        } catch (InsufficientPointsException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        service.printStatement("C101");
        service.printReport();
    }
}