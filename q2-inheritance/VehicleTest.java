/*
 * Name: ETORNAM WUGAH
 * Student ID: 22458421
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina to Circle"),
            new Taxi("GR-5678-24", 10.0, true),
            new IntercityBus("GW-9012-24", 45, 20.0, "STC"),
            new VipBus("GA-3456-24", 30, 30.0, "VIP Jeoun", true)
        };

        double distance = 20.0;

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for %.1f km: GH₵%.2f%n",
                    distance, vehicle.calculateFare(distance));

            System.out.println("--------------------------------");
        }
    }
}