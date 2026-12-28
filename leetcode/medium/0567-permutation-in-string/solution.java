
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        // Store frequencies of s1 and first window of s2
        for (int i = 0; i < n; i++) {
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if (matches(freq1, freq2)) {
            return true;
        }

        // Slide the window
        for (int i = n; i < m; i++) {

            // Add new character
            freq2[s2.charAt(i) - 'a']++;

            // Remove outgoing character
            freq2[s2.charAt(i - n) - 'a']--;

            if (matches(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }

    private boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
