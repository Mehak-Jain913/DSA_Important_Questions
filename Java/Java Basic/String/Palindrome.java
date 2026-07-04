public class Palindrome {
    public static void isPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                System.out.println("Not a palindrome!");
            }
        }
        System.out.println("Palindrome!");
    }

    public static void main(String[] args) {
        String str = new String("malayalam");
        isPalindrome(str);
    }
}

// Commonly used String methods in Java:

/*
 * 
 * length() -> returns the length of the string.
 * charAt(i) -> returns the character at the specified index.
 * contains() -> checks if the string contains a specified sequence of
 * characters.
 * toLowerCase() -> converts all characters in the string to lowercase.
 * toUpperCase() -> converts all characters in the string to uppercase.
 * equals() -> compares two strings for equality.
 * substring() -> extracts a portion of the string based on specified indices->
 * returns a new string->last index is exclusive.
 * trim() -> removes leading and trailing whitespace from the string.
 * replace() -> replaces occurrences of a specified character or substring with
 * another character or substring.
 * split() -> splits the string into an array of substrings based on a specified
 * delimiter or regex.
 * indexOf() -> returns the index of the first occurrence of a specified
 * character or substring.
 * lastIndexOf() -> returns the index of the last occurrence of a specified
 * character or substring.
 * valueOf() -> converts different data types (like int, float, etc.) to their
 * string representation.
 * toCharArray() -> converts the string into an array of characters.
 * format() -> formats a string using specified format specifiers and arguments.
 * equalsIgnoreCase() -> compares two strings for equality, ignoring case
 * differences.
 * compareTo() -> compares two strings lexicographically -> lexicographically
 * means dictionary order.
 * 
 */
