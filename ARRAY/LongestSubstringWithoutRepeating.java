package ARRAY;

import java.util.HashMap;

public class LongestSubstringWithoutRepeating {

    /**
     * Finds the length of the longest substring without repeating characters
     * using the Sliding Window + HashMap approach.
     * Time Complexity: O(N)
     * Space Complexity: O(min(N, M)) where M is character set size
     */
    public static int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            // If character was seen inside the current window, jump left pointer past it
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= left) {
                left = lastSeen.get(ch) + 1;
            }

            lastSeen.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("Max Length (abcabcbb): " + lengthOfLongestSubstring("abcabcbb")); // Expected: 3
        System.out.println("Max Length (bbbbb): " + lengthOfLongestSubstring("bbbbb"));       // Expected: 1
        System.out.println("Max Length (pwwkew): " + lengthOfLongestSubstring("pwwkew"));     // Expected: 3
    }
}
