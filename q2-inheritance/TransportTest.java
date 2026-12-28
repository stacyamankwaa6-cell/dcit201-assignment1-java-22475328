public class TransportTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
                new Taxi("GT-5678-23", 10.00, true),
                new IntercityBus("AS-4321-22", 45, 20.00, "STC"),
                new VipBus("GW-8765-24", 30, 20.00, "VIP Jeoun", true)
        };

        double km = 10;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}