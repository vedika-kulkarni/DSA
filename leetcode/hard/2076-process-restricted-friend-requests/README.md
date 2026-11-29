# Process Restricted Friend Requests

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an integer `n` indicating the number of people in a network. Each person is labeled from `0` to `n - 1`.

You are also given a  **0-indexed**  2D integer array `restrictions`, where `restrictions[i] = [xi, yi]` means that person `xi` and person `yi`  **cannot** become  **friends**, either  **directly**  or  **indirectly**  through other people.

Initially, no one is friends with each other. You are given a list of friend requests as a  **0-indexed**  2D integer array `requests`, where `requests[j] = [uj, vj]` is a friend request between person `uj` and person `vj`.

A friend request is  **successful** if `uj` and `vj` can be  **friends**. Each friend request is processed in the given order (i.e., `requests[j]` occurs before `requests[j + 1]`), and upon a successful request, `uj` and `vj`  **become direct friends**  for all future friend requests.

Return  *a  **boolean array*** `result`, *where each* `result[j]` *is* `true` *if the* `jth` *friend request is  **successful**  or* `false` *if it is not*.

 **Note:**  If `uj` and `vj` are already direct friends, the request is still  **successful**.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
Output: [true,false]
Explanation:
Request 0: Person 0 and person 2 can be friends, so they become direct friends. 
Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends (1--2--0).

```

 **Example 2:** 

```
Input: n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
Output: [true,false]
Explanation:
Request 0: Person 1 and person 2 can be friends, so they become direct friends.
Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends (0--2--1).

```

 **Example 3:** 

```
Input: n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
Output: [true,false,true,false]
Explanation:
Request 0: Person 0 and person 4 can be friends, so they become direct friends.
Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
Request 2: Person 3 and person 1 can be friends, so they become direct friends.
Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends (0--4--3--1).

```

 

 **Constraints:** 

- 2 <= n <= 1000
- 0 <= restrictions.length <= 1000
- restrictions[i].length == 2
- 0 <= xi, yi <= n - 1
- xi != yi
- 1 <= requests.length <= 1000
- requests[j].length == 2
- 0 <= uj, vj <= n - 1
- uj != vj

## Solution

**Language:** Java  
**Runtime:** 66 ms (beats 54.14%)  
**Memory:** 46.7 MB (beats 59.12%)  
**Submitted:** 2026-11-29T05:07:19.431Z  

```java

class Solution {
    int[] parent;
    int[] size;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(u, v);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int x, int y) {
        x = find(x);
        y = find(y);

        if (x == y) return;

        if (size[x] < size[y]) {
            int temp = x;
            x = y;
            y = temp;
        }

        parent[y] = x;
        size[x] += size[y];
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/process-restricted-friend-requests/)