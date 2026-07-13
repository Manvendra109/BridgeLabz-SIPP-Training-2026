public class VehicleManagement {
    static class Vehicle {
        protected final int maxSpeed;
        protected final String model;

        Vehicle(int maxSpeed, String model) {
            this.maxSpeed = maxSpeed;
            this.model = model;
        }

        public void displayVehicleDetails() {
            System.out.println("Model: " + model);
            System.out.println("Max Speed: " + maxSpeed + " km/h");
        }
    }

    interface Refuelable {
        void refuel();
    }

    static class ElectricVehicle extends Vehicle {
        private final int batteryCapacity;

        ElectricVehicle(int maxSpeed, String model, int batteryCapacity) {
            super(maxSpeed, model);
            this.batteryCapacity = batteryCapacity;
        }

        public void charge() {
            System.out.println(model + " is charging its " + batteryCapacity + " kWh battery.");
        }

        @Override
        public void displayVehicleDetails() {
            super.displayVehicleDetails();
            System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        }
    }

    static class PetrolVehicle extends Vehicle implements Refuelable {
        private final double fuelTankCapacity;

        PetrolVehicle(int maxSpeed, String model, double fuelTankCapacity) {
            super(maxSpeed, model);
            this.fuelTankCapacity = fuelTankCapacity;
        }

        @Override
        public void refuel() {
            System.out.println(model + " is being refueled with a " + fuelTankCapacity + " liter tank.");
        }

        @Override
        public void displayVehicleDetails() {
            super.displayVehicleDetails();
            System.out.println("Fuel Tank Capacity: " + fuelTankCapacity + " liters");
        }
    }

    public static void main(String[] args) {
        ElectricVehicle electricVehicle = new ElectricVehicle(180, "Tesla Model 3", 75);
        PetrolVehicle petrolVehicle = new PetrolVehicle(160, "Honda City", 40.0);

        electricVehicle.displayVehicleDetails();
        electricVehicle.charge();

        System.out.println();

        petrolVehicle.displayVehicleDetails();
        petrolVehicle.refuel();
        System.out.println("PetrolVehicle is Refuelable: " + (petrolVehicle instanceof Refuelable));
    }
}