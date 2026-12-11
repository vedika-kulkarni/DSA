# Valid Arrangement of Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a  **0-indexed**  2D integer array `pairs` where `pairs[i] = [starti, endi]`. An arrangement of `pairs` is  **valid**  if for every index `i` where `1 <= i < pairs.length`, we have `endi-1 == starti`.

Return  ***any**  valid arrangement of *`pairs`.

 **Note:**  The inputs will be generated such that there exists a valid arrangement of `pairs`.

 

Original
Java
 **Example 1:** 

```
Input: pairs = [[5,1],[4,5],[11,9],[9,4]]
Output: [[11,9],[9,4],[4,5],[5,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 9 == 9 = start1 
end1 = 4 == 4 = start2
end2 = 5 == 5 = start3

```

 **Example 2:** 

```
Input: pairs = [[1,3],[3,2],[2,1]]
Output: [[1,3],[3,2],[2,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 3 == 3 = start1
end1 = 2 == 2 = start2
The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.

```

 **Example 3:** 

```
Input: pairs = [[1,2],[1,3],[2,1]]
Output: [[1,2],[2,1],[1,3]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 2 == 2 = start1
end1 = 1 == 1 = start2

```

 

 **Constraints:** 

- 1 <= pairs.length <= 105
- pairs[i].length == 2
- 0 <= starti, endi <= 109
- starti != endi
- No two pairs are exactly the same.
- There exists a valid arrangement of pairs.

## Solution

**Language:** Java  
**Runtime:** 166 ms (beats 64.32%)  
**Memory:** 282.4 MB (beats 19.03%)  
**Submitted:** 2026-12-11T13:26:19.929Z  

```java

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).poll());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/valid-arrangement-of-pairs/)