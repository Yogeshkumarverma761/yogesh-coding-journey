
import java.util.*;

class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {

        // Stores frequency of each valid substring
        HashMap<String, Integer> map = new HashMap<>();

        // Stores frequency of characters in the current window
        HashMap<Character, Integer> freq = new HashMap<>();

        int left = 0;
        int ans = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add current character to the window
            char ch = s.charAt(right);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            // Maintain window size equal to minSize
            if (right - left + 1 > minSize) {

                char remove = s.charAt(left);

                freq.put(remove, freq.get(remove) - 1);

                // Remove character if its frequency becomes zero
                if (freq.get(remove) == 0) {
                    freq.remove(remove);
                }

                left++;
            }

            // Check when window size becomes minSize
            if (right - left + 1 == minSize) {

                // Check distinct character condition
                if (freq.size() <= maxLetters) {

                    // Extract current substring
                    String sub = s.substring(left, right + 1);

                    // Update its occurrence count
                    int count = map.getOrDefault(sub, 0) + 1;
                    map.put(sub, count);

                    // Update maximum frequency
                    ans = Math.max(ans, count);
                }
            }
        }

        return ans;
    }
}