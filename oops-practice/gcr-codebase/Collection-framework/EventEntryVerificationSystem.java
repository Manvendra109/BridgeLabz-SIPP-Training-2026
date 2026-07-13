import java.util.HashSet;

public class EventEntryVerificationSystem {
    private final HashSet<String> participantEmails = new HashSet<>();

    public void registerParticipant(String emailId) {
        if (participantEmails.add(emailId.toLowerCase())) {
            System.out.println("Registered: " + emailId);
        } else {
            System.out.println("Duplicate rejected: " + emailId);
        }
    }

    public void displayParticipants() {
        System.out.println("Unique registered participants:");
        for (String emailId : participantEmails) {
            System.out.println(emailId);
        }
        System.out.println("Total attendees eligible to enter: " + participantEmails.size());
    }

    public static void main(String[] args) {
        EventEntryVerificationSystem eventSystem = new EventEntryVerificationSystem();

        eventSystem.registerParticipant("alice@example.com");
        eventSystem.registerParticipant("bob@example.com");
        eventSystem.registerParticipant("alice@example.com");
        eventSystem.registerParticipant("charlie@example.com");

        System.out.println();
        eventSystem.displayParticipants();
    }
}