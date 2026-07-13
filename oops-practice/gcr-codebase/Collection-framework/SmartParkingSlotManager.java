import java.util.ArrayList;

public class SmartParkingSlotManager {
    private final ArrayList<String> parkedVehicles = new ArrayList<>();

    public void parkVehicle(String registrationNumber) {
        if (parkedVehicles.contains(registrationNumber)) {
            System.out.println("Vehicle already parked: " + registrationNumber);
            return;
        }

        parkedVehicles.add(registrationNumber);
        System.out.println("Vehicle entered: " + registrationNumber);
    }

    public void removeVehicle(String registrationNumber) {
        if (parkedVehicles.remove(registrationNumber)) {
            System.out.println("Vehicle exited: " + registrationNumber);
        } else {
            System.out.println("Vehicle not found: " + registrationNumber);
        }
    }

    public void searchVehicle(String registrationNumber) {
        boolean found = parkedVehicles.contains(registrationNumber);
        System.out.println(registrationNumber + " is " + (found ? "currently parked" : "not parked"));
    }

    public void displayParkedVehicles() {
        System.out.println("Parked Vehicles:");
        for (String registrationNumber : parkedVehicles) {
            System.out.println(registrationNumber);
        }
        System.out.println("Total occupied slots: " + parkedVehicles.size());
    }

    public static void main(String[] args) {
        SmartParkingSlotManager parkingManager = new SmartParkingSlotManager();

        parkingManager.parkVehicle("MH12AB1234");
        parkingManager.parkVehicle("KA05CD5678");
        parkingManager.parkVehicle("DL09EF9012");

        System.out.println();
        parkingManager.searchVehicle("KA05CD5678");
        parkingManager.searchVehicle("TN10ZZ9999");

        System.out.println();
        parkingManager.removeVehicle("DL09EF9012");

        System.out.println();
        parkingManager.displayParkedVehicles();
    }
}