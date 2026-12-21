package ARRAY;

public class ValidAnagram {

    /**
     * Checks if two strings are anagrams using a fixed-size frequency array.
     * Assumes lowercase English letters ('a' - 'z').
     * Time Complexity: O(N)
     * Space Complexity: O(1) (fixed 26-element array)
     */
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Is Anagram (anagram, nagaram): " + isAnagram("anagram", "nagaram")); // Expected: true
        System.out.println("Is Anagram (rat, car): " + isAnagram("rat", "car"));             // Expected: false
    }
}
