package codilityUtils;

/**
 * Purpose: find the length of the longest valid password from a space-separated input string,
 * or return -1 if none.
 *
 * Rules applied by isValidPassword:
 * - Reject if length is less than 5 or greater than 12.
 * - Only letters and digits are allowed; any other character causes rejection.
 * - Must contain at least one uppercase letter, one lowercase letter, and one digit.
 * - The number of letters must be even.
 * - The number of digits must be odd.
 *
 * solution(String S):
 * - Split S by spaces into candidate passwords.
 * - For each candidate, call isValidPassword.
 * - If valid, update longestLength with the maximum length seen.
 * - Return longestLength (starts as -1 to indicate no valid password).
 *
 * isValidPassword(String password):
 * - First check length bounds.
 * - Iterate characters once to count letters and digits and to reject invalid characters.
 * - Iterate (or reuse counts) to check presence of uppercase, lowercase and digits.
 * - Enforce parity rules: letters even, digits odd.
 *
 * main:
 * - Demonstrates usage with sample input and prints the result.
 *
 * Summary: the program checks each word for allowed characters, required character types,
 * and parity rules, then returns the length of the longest word that satisfies all conditions.
 */
public class LongestPasswordChecker {

    /**
     * Returns the length of the longest valid password in the input string S,
     * or -1 if no valid password is found.
     *
     * @param S space-separated candidate passwords
     * @return length of the longest valid password or -1
     */
    public int solution(String S) {
        String[] passwords = S.split(" ");
        int longestLength = -1;

        for (String password : passwords) {
            if (isValidPassword(password)) {
                longestLength = Math.max(longestLength, password.length());
            }
        }

        return longestLength;
    }

    /**
     * Validates a single password against the defined rules:
     * - length between 5 and 12 (inclusive)
     * - contains only letters and digits
     * - contains at least one uppercase, one lowercase, and one digit
     * - letter count is even
     * - digit count is odd
     *
     * @param password candidate password
     * @return true if password is valid, false otherwise
     */
    private boolean isValidPassword(String password) {
        int letterCount = 0;
        int digitCount = 0;
        if (password.length() < 5 || password.length() > 12) {
            return false;
        }

        // Count letters and digits and reject invalid characters early
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isLetter(ch)) {
                letterCount++;
            } else if (Character.isDigit(ch)) {
                digitCount++;
            } else {
                return false; // Invalid character
            }
        }

        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;

        // Check presence of required character types
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(ch)) {
                hasLowerCase = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                return false; // Invalid character (defensive)
            }
        }

        // All checks: required types and parity of counts
        return hasUpperCase && hasLowerCase && hasDigit && letterCount % 2 == 0 && digitCount % 2 == 1;
    }

    /**
     * Example usage.
     */
    public static void main(String[] args) {
        LongestPasswordChecker checker = new LongestPasswordChecker();
        String input = "test 5a0A passWord1 12345";
        int result = checker.solution(input);
        System.out.println("Longest valid password length: " + result);
    }

}
