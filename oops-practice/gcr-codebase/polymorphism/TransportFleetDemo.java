public class TransportFleetDemo {
    static class Vehicle {
        protected final String vehicleName;

        Vehicle(String vehicleName) {
            this.vehicleName = vehicleName;
        }

        double fuelCost(double km) {
            return 0.0;
        }

        void displayCost(double km) {
            System.out.println(vehicleName + " fuel cost for " + km + " km = " + fuelCost(km));
        }
    }

    static class Car extends Vehicle {
        Car(String vehicleName) {
            super(vehicleName);
        }

        @Override
        double fuelCost(double km) {
            return km * 6.5;
        }
    }

    static class Bus extends Vehicle {
        Bus(String vehicleName) {
            super(vehicleName);
        }

        @Override
        double fuelCost(double km) {
            return km * 12.0;
        }
    }

    static class Bike extends Vehicle {
        Bike(String vehicleName) {
            super(vehicleName);
        }

        @Override
        double fuelCost(double km) {
            return km * 2.2;
        }
    }

    static class ElectricCar extends Vehicle {
        ElectricCar(String vehicleName) {
            super(vehicleName);
        }

        @Override
        double fuelCost(double km) {
            return km * 0.8;
        }

        double chargingCost(double km) {
            return km * 0.8;
        }
    }

    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Car("Sedan"),
                new Bus("City Bus"),
                new Bike("Sport Bike"),
                new ElectricCar("EV Sedan")
        };

        double distance = 100;

        for (Vehicle vehicle : fleet) {
            vehicle.displayCost(distance);

            if (vehicle instanceof ElectricCar electricCar) {
                System.out.println(electricCar.vehicleName + " charging cost for " + distance + " km = " + electricCar.chargingCost(distance));
            }
        }
    }
}