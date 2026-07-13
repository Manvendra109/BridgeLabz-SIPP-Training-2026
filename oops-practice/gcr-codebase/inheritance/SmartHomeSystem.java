public class SmartHomeSystem {
    static class Device {
        protected final String deviceId;
        protected final String status;

        Device(String deviceId, String status) {
            this.deviceId = deviceId;
            this.status = status;
        }

        public void displayStatus() {
            System.out.println("Device ID: " + deviceId);
            System.out.println("Status: " + status);
        }
    }

    static class Thermostat extends Device {
        private final double temperatureSetting;

        Thermostat(String deviceId, String status, double temperatureSetting) {
            super(deviceId, status);
            this.temperatureSetting = temperatureSetting;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("Temperature Setting: " + temperatureSetting + " C");
        }
    }

    public static void main(String[] args) {
        Thermostat thermostat = new Thermostat("DEV-201", "Online", 23.5);
        thermostat.displayStatus();
    }
}