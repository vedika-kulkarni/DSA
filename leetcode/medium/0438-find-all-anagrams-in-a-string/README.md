# Find All Anagrams in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings `s` and `p`, return an array of all the start indices of `p`'s anagrams in `s`. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".

```

 **Example 2:** 

```
Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".

```

 

 **Constraints:** 

- `1 <= s.length, p.length <= 3 * 104`
- `s` and `p` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 91.41%)  
**Memory:** 46.2 MB (beats 69.94%)  
**Submitted:** 2026-12-29T15:46:59.553Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/find-all-anagrams-in-a-string/)