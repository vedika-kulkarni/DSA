
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int k = p.length();

        if (k > n) {
            return result;
        }

        int[] freqP = new int[26];
        int[] freqS = new int[26];

        // Store frequency of pattern and first window
        for (int i = 0; i < k; i++) {
            freqP[p.charAt(i) - 'a']++;
            freqS[s.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(freqP, freqS)) {
            result.add(0);
        }

        // Slide the window
        for (int right = k; right < n; right++) {

            // Add incoming character
            freqS[s.charAt(right) - 'a']++;

            // Remove outgoing character
            freqS[s.charAt(right - k) - 'a']--;

            // Compare frequencies
            if (Arrays.equals(freqP, freqS)) {
                result.add(right - k + 1);
            }
        }

        return result;
    }
}
