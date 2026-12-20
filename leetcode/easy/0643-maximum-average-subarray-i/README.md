# Maximum Average Subarray I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a contiguous subarray whose **length is equal to** `k` that has the maximum average value and return *this value*. Any answer with a calculation error less than `10-5` will be accepted.

 

Original
Java
 **Example 1:** 

```
Input:
int[] nums = new int[]{1, 12, -5, -6, 50, 3};
int k = 4;
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75

```

 **Example 2:** 

```
Input:
int[] nums = new int[]{5};
int k = 1;
Output: 5.00000

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= k <= n <= 105`
- `-104 <= nums[i] <= 104`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 89.65%)  
**Memory:** 68.8 MB (beats 85.80%)  
**Submitted:** 2026-12-20T08:34:39.647Z  

```java
class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int sum = 0;

        // Calculate sum of first k elements
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {
            sum = sum + nums[i] - nums[i - k];

            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-average-subarray-i/)