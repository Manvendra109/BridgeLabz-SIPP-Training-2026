interface Trackable {
    void logActivity();

    default void resetData() {
        System.out.println("Activity data reset.");
    }
}

interface Reportable {
    void generateReport();
}

interface Notifiable {
    void sendAlert();
}

class FitnessDevice implements Trackable, Reportable, Notifiable {
        private final String deviceName;
        private final int steps;
        private final int calories;

        FitnessDevice(String deviceName, int steps, int calories) {
            this.deviceName = deviceName;
            this.steps = steps;
            this.calories = calories;
        }

        @Override
        public void logActivity() {
            System.out.println(deviceName + " logged steps: " + steps + ", calories: " + calories);
        }

        @Override
        public void generateReport() {
            System.out.println("Report for " + deviceName + ": steps=" + steps + ", calories=" + calories);
        }

        @Override
        public void sendAlert() {
            System.out.println("Alert: " + deviceName + " needs attention.");
        }
    }

public class FitnessTrackerDemo {

    public static void main(String[] args) {
        FitnessDevice device = new FitnessDevice("FitPro X", 8200, 410);
        device.logActivity();
        device.generateReport();
        device.sendAlert();
        device.resetData();
        System.out.println("One class can implement multiple interfaces, but Java does not allow extending multiple classes.");
    }
}