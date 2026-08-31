package codilityUtils;
import java.util.*;
public class LongestSubstring {

    public String longestSubstringWithoutRepeatingCharacters(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        int maxLength = 0;
        String longestSubstring = "";
        int left = 0;
        Map<Character, Integer> charIndexMap = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            if (charIndexMap.containsKey(currentChar) && charIndexMap.get(currentChar) >= left) {
                left = charIndexMap.get(currentChar) + 1;
            }

            charIndexMap.put(currentChar, right);
            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                longestSubstring = s.substring(left, right + 1);
            }
        }

        return longestSubstring;
    }

    public String longestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        int maxLength = 0;
        String longestSubstring = "";
        int left = 0;
        Set<Character> charSet = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            while (charSet.contains(currentChar)) {
                charSet.remove(s.charAt(left));
                left++;
            }

            charSet.add(currentChar);
            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                longestSubstring = s.substring(left, right + 1);
            }
        }

        return longestSubstring;
    }

    public static void main(String[] args) {
        LongestSubstring ls = new LongestSubstring();
        String input = "abcabcbb";
        String result = ls.longestSubstringWithoutRepeatingCharacters(input);
        System.out.println("Longest substring without repeating characters: " + result);

        String result2 = ls.longestSubstring(input);
        System.out.println("Longest substring without repeating characters (using set): " + result2);
    }
}
