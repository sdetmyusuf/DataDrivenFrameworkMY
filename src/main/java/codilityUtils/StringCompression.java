package codilityUtils;

public class StringCompression {

    public int solution(String S) {
        // write your code in Java SE 8
        if (S == null || S.length() == 0) {
            return 0;
        }

        int compressedLength = 0;
        int count = 1;

        for (int i = 1; i < S.length(); i++) {
            if (S.charAt(i) == S.charAt(i - 1)) {
                count++;
            } else {
                compressedLength += 1 + String.valueOf(count).length();
                count = 1;
            }
        }

        // Account for the last group of characters
        compressedLength += 1 + String.valueOf(count).length();

        return compressedLength;
    }

    public String compressString(String S) {
        if (S == null || S.length() == 0) {
            return "";
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i < S.length(); i++) {
            if (S.charAt(i) == S.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(S.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        // Account for the last group of characters
        compressed.append(S.charAt(S.length() - 1)).append(count);

        return compressed.toString();
    }

    public static void main(String[] args) {
        StringCompression sc = new StringCompression();
        String input = "aabcccccaaa";
        int result = sc.solution(input);
        System.out.println("Compressed length: " + result);

        String compressedString = sc.compressString(input);
        System.out.println("Compressed string: " + compressedString);
    }
}

