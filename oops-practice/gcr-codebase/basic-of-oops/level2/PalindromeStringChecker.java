public class PalindromeStringChecker {
    String text;

    public PalindromeStringChecker(String text) {
        this.text = text;
    }

    public boolean isPalindrome() {
        String cleaned = text.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public void displayResult() {
        System.out.println(text + (isPalindrome() ? " is a palindrome" : " is not a palindrome"));
    }

    public static void main(String[] args) {
        PalindromeStringChecker checker = new PalindromeStringChecker("Madam");
        checker.displayResult();
    }
}