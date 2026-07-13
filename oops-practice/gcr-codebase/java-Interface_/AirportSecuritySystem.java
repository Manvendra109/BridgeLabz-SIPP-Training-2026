interface LuggageScanner {
    boolean scanLuggage(String luggageTag);

    default void displaySecurityGuidelines() {
        System.out.println("Guideline from luggage scanner: keep luggage tags visible and intact.");
    }
}

interface PassportVerifier {
    boolean verifyPassport(String passportNo);

    default void displaySecurityGuidelines() {
        System.out.println("Guideline from passport verifier: carry a valid passport and boarding pass.");
    }

    static boolean isPassportNumberValid(String passportNo) {
        return passportNo != null && passportNo.matches("[A-Z]{2}[0-9]{7}");
    }
}

public class AirportSecuritySystem implements LuggageScanner, PassportVerifier {

    @Override
    public boolean scanLuggage(String luggageTag) {
        return luggageTag != null && luggageTag.startsWith("LG") && luggageTag.length() >= 6;
    }

    @Override
    public boolean verifyPassport(String passportNo) {
        return PassportVerifier.isPassportNumberValid(passportNo);
    }

    @Override
    public void displaySecurityGuidelines() {
        LuggageScanner.super.displaySecurityGuidelines();
        PassportVerifier.super.displaySecurityGuidelines();
        System.out.println("Airport security uses both luggage and passport checks.");
    }

    public static void main(String[] args) {
        String[] passengerNames = {"Asha", "Vikram", "Neha"};
        String[] luggageTags = {"LG1023", "BADTAG", "LG7788"};
        String[] passportNumbers = {"AB1234567", "XZ7654321", "A12345678"};

        AirportSecuritySystem securitySystem = new AirportSecuritySystem();
        securitySystem.displaySecurityGuidelines();

        for (int i = 0; i < passengerNames.length; i++) {
            boolean luggageOk = securitySystem.scanLuggage(luggageTags[i]);
            boolean passportOk = securitySystem.verifyPassport(passportNumbers[i]);
            boolean canBoard = luggageOk && passportOk;

            System.out.println(passengerNames[i] + " -> luggage=" + luggageOk + ", passport=" + passportOk + ", can board=" + canBoard);
        }
    }
}