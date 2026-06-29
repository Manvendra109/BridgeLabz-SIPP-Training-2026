import java.util.Scanner;

public class VowelConsonantTypeTable {
    private static String getCharacterType(char character) {
        if (character >= 65 && character <= 90) {
            character = (char) (character + 32);
        }

        if (character >= 97 && character <= 122) {
            if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u') {
                return "Vowel";
            }
            return "Consonant";
        }

        return "Not a Letter";
    }

    private static String[][] buildCharacterTypeTable(String text) {
        String[][] table = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            table[i][0] = String.valueOf(text.charAt(i));
            table[i][1] = getCharacterType(text.charAt(i));
        }
        return table;
    }

    private static void displayTable(String[][] table) {
        System.out.printf("%-15s %-15s%n", "Character", "Type");
        for (String[] row : table) {
            System.out.printf("%-15s %-15s%n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[][] table = buildCharacterTypeTable(text);
        displayTable(table);

        scanner.close();
    }
}
