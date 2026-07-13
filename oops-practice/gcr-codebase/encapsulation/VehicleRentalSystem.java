public class VehicleRentalSystem {
    abstract static class Vehicle {
        private String vehicleNumber;
        private String vehicleType;

        Vehicle(String vehicleNumber, String vehicleType) {
            this.vehicleNumber = vehicleNumber;
            this.vehicleType = vehicleType;
        }

        public String getVehicleNumber() {
            return vehicleNumber;
        }

        public void setVehicleNumber(String vehicleNumber) {
            this.vehicleNumber = vehicleNumber;
        }

        public String getVehicleType() {
            return vehicleType;
        }

        public void setVehicleType(String vehicleType) {
            this.vehicleType = vehicleType;
        }

        public void displayVehicleDetails() {
            System.out.println("Vehicle Number: " + vehicleNumber);
            System.out.println("Vehicle Type: " + vehicleType);
        }

        public abstract double calculateRentalCost(int days);
    }

    static class Car extends Vehicle {
        private double dailyRate;

        Car(String vehicleNumber, String vehicleType, double dailyRate) {
            super(vehicleNumber, vehicleType);
            this.dailyRate = dailyRate;
        }

        public double getDailyRate() {
            return dailyRate;
        }

        public void setDailyRate(double dailyRate) {
            this.dailyRate = dailyRate;
        }

        @Override
        public double calculateRentalCost(int days) {
            return days * dailyRate;
        }
    }

    static class Bike extends Vehicle {
        private double dailyRate;

        Bike(String vehicleNumber, String vehicleType, double dailyRate) {
            super(vehicleNumber, vehicleType);
            this.dailyRate = dailyRate;
        }

        public double getDailyRate() {
            return dailyRate;
        }

        public void setDailyRate(double dailyRate) {
            this.dailyRate = dailyRate;
        }

        @Override
        public double calculateRentalCost(int days) {
            return days * dailyRate;
        }
    }

    static class Truck extends Vehicle {
        private double dailyRate;
        private double loadingCharge;

        Truck(String vehicleNumber, String vehicleType, double dailyRate, double loadingCharge) {
            super(vehicleNumber, vehicleType);
            this.dailyRate = dailyRate;
            this.loadingCharge = loadingCharge;
        }

        public double getDailyRate() {
            return dailyRate;
        }

        public void setDailyRate(double dailyRate) {
            this.dailyRate = dailyRate;
        }

        public double getLoadingCharge() {
            return loadingCharge;
        }

        public void setLoadingCharge(double loadingCharge) {
            this.loadingCharge = loadingCharge;
        }

        @Override
        public double calculateRentalCost(int days) {
            return (days * dailyRate) + loadingCharge;
        }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("CAR101", "Car", 1200),
                new Bike("BIKE202", "Bike", 450),
                new Truck("TRK303", "Truck", 2200, 1500)
        };

        int days = 3;

        for (Vehicle vehicle : vehicles) {
            vehicle.displayVehicleDetails();
            System.out.println("Rental Cost for " + days + " days: " + vehicle.calculateRentalCost(days));
            System.out.println();
        }
    }
}