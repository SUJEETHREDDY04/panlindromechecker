public class palindrome {

    public static boolean isPalindrome(String str, int start, int end) {
        if (start >= end) return true;

        if (str.charAt(start) != str.charAt(end)) return false;

        return isPalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {
        String input = "madam";
        input = input.toLowerCase().replaceAll("[^a-z0-9]", ""); // Ignore spaces/symbols

        if (isPalindrome(input, 0, input.length() - 1)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
