// Terkpetey Ishmael Teye
// ID; 22466192
// question 2
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra to Madina"),
            new Taxi("GR-5678-24", 10.00, true),
            new IntercityBus("GR-9012-24", 50, 20.00, "STC"),
            new VipBus("GR-3456-24", 40, 30.00, "VIP Jeoun", true)
        };

        double distance = 20;

        System.out.println("===== TRANSPORT FARE REPORT =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for %.0f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));

            System.out.println("--------------------------------");
        }
    }
}