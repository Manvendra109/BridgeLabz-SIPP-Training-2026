import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class AddressBookApp {
    static class Contact {
        private final String name;
        private final String phone;
        private final String email;

        Contact(String name, String phone, String email) {
            this.name = name;
            this.phone = phone;
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public String getPhone() {
            return phone;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
        }
    }

    static class AddressBook {
        private final ArrayList<Contact> contacts = new ArrayList<>();
        private final HashMap<String, Contact> contactsByName = new HashMap<>();
        private final HashSet<String> phoneNumbers = new HashSet<>();

        public void addContact(String name, String phone, String email) {
            if (phoneNumbers.contains(phone)) {
                System.out.println("Duplicate phone number rejected: " + phone);
                return;
            }

            Contact contact = new Contact(name, phone, email);
            contacts.add(contact);
            contactsByName.put(name.toLowerCase(), contact);
            phoneNumbers.add(phone);
            System.out.println("Contact added: " + name);
        }

        public Contact searchContact(String name) {
            return contactsByName.get(name.toLowerCase());
        }

        public void deleteContact(String name) {
            Contact contact = contactsByName.remove(name.toLowerCase());
            if (contact == null) {
                System.out.println("Contact not found: " + name);
                return;
            }

            contacts.remove(contact);
            phoneNumbers.remove(contact.getPhone());
            System.out.println("Contact deleted: " + name);
        }

        public void displayContactsSortedByName() {
            ArrayList<Contact> sortedContacts = new ArrayList<>(contacts);
            Collections.sort(sortedContacts, Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));

            System.out.println("Address Book Contacts:");
            for (Contact contact : sortedContacts) {
                System.out.println(contact);
            }
        }
    }

    public static void main(String[] args) {
        AddressBook addressBook = new AddressBook();

        addressBook.addContact("Asha", "9876543210", "asha@example.com");
        addressBook.addContact("Ravi", "9123456780", "ravi@example.com");
        addressBook.addContact("Meera", "9988776655", "meera@example.com");
        addressBook.addContact("Kabir", "9876543210", "kabir@example.com");

        System.out.println();
        Contact foundContact = addressBook.searchContact("Ravi");
        System.out.println("Search result: " + (foundContact != null ? foundContact : "Not found"));

        System.out.println();
        addressBook.deleteContact("Meera");

        System.out.println();
        addressBook.displayContactsSortedByName();
    }
}