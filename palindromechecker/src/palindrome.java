public class IgnoreCaseSpacePalindrome {

    // Recursive palindrome check
    public static boolean isPalindrome(String str, int start, int end) {
        if (start >= end) return true;                 // Base case
        if (str.charAt(start) != str.charAt(end)) return false;  // Mismatch
        return isPalindrome(str, start + 1, end - 1); // Recurse inward
    }

    public static void main(String[] args) {
        String input = "A man, a plan, a canal, Panama";

        // Normalize: remove spaces/punctuation & convert to lowercase
        String normalized = input.toLowerCase().replaceAll("[^a-z0-9]", "");

        if (isPalindrome(normalized, 0, normalized.length() - 1)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
