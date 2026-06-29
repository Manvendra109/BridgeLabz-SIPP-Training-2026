import java.util.Scanner;

public class VowelConsonantCountUsingCharAt {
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

    private static int[] countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            String type = getCharacterType(text.charAt(i));
            if (type.equals("Vowel")) {
                vowels++;
            } else if (type.equals("Consonant")) {
                consonants++;
            }
        }

        return new int[] { vowels, consonants };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        int[] counts = countVowelsAndConsonants(text);
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);

        scanner.close();
    }
}
