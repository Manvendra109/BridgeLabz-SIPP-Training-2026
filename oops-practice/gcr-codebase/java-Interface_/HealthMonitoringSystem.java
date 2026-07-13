interface HeartRateMonitor {
    boolean isHeartRateNormal(int heartRate);

    default void displayHealthTips() {
        System.out.println("Tip from heart rate monitor: stay hydrated and exercise regularly.");
    }

    static boolean isPatientIdValid(String patientId) {
        return patientId != null && patientId.matches("PT[0-9]{4}");
    }
}

interface TemperatureMonitor {
    boolean isTemperatureNormal(double temperature);

    default void displayHealthTips() {
        System.out.println("Tip from temperature monitor: monitor fever and rest when needed.");
    }
}

public class HealthMonitoringSystem implements HeartRateMonitor, TemperatureMonitor {

    @Override
    public boolean isHeartRateNormal(int heartRate) {
        return heartRate >= 60 && heartRate <= 100;
    }

    @Override
    public boolean isTemperatureNormal(double temperature) {
        return temperature >= 36.1 && temperature <= 37.2;
    }

    @Override
    public void displayHealthTips() {
        HeartRateMonitor.super.displayHealthTips();
        TemperatureMonitor.super.displayHealthTips();
        System.out.println("Combined tip: track both pulse and temperature for early alerts.");
    }

    public static void main(String[] args) {
        String[] patientNames = {"Rita", "Sameer", "Deepa"};
        String[] patientIds = {"PT1001", "PT1002", "XX9999"};
        int[] heartRates = {72, 110, 88};
        double[] temperatures = {36.8, 38.1, 36.5};

        HealthMonitoringSystem system = new HealthMonitoringSystem();
        system.displayHealthTips();

        for (int i = 0; i < patientNames.length; i++) {
            boolean idValid = HeartRateMonitor.isPatientIdValid(patientIds[i]);
            boolean heartRateNormal = system.isHeartRateNormal(heartRates[i]);
            boolean temperatureNormal = system.isTemperatureNormal(temperatures[i]);
            String status = idValid && heartRateNormal && temperatureNormal ? "STABLE" : "NEEDS ATTENTION";

            System.out.println(patientNames[i]
                    + " | ID valid=" + idValid
                    + " | heartRate=" + heartRates[i]
                    + " | temperature=" + temperatures[i]
                    + " | report=" + status);
        }
    }
}