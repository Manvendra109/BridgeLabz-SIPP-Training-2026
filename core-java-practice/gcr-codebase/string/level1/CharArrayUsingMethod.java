import java.util.Scanner;

public class CharArrayUsingMethod {
    private static char[] getCharacters(String text) {
        char[] characters = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }
        return characters;
    }

    private static boolean compareArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.next();

        char[] usingMethod = getCharacters(text);
        char[] usingBuiltIn = text.toCharArray();

        System.out.print("Characters using method: ");
        for (char character : usingMethod) {
            System.out.print(character + " ");
        }
        System.out.println();

        System.out.print("Characters using toCharArray(): ");
        for (char character : usingBuiltIn) {
            System.out.print(character + " ");
        }
        System.out.println();

        System.out.println("Both arrays are same: " + compareArrays(usingMethod, usingBuiltIn));

        scanner.close();
    }
}
