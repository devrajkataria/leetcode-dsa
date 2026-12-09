# 682. Baseball Game

**Difficulty:** Easy | **Topic:** Stack | [Problem Link](https://leetcode.com/problems/baseball-game/) | [Code](./Solution.java)

# Intuition
Every operation depends only on the most recent scores, and `C` removes the latest one. "Latest first" is exactly how a stack (LIFO) works, so I used a stack.

# Approach
1. Traverse `operations` one by one.
2. Number: push it.
3. `C`: pop the top (cancel the previous score).
4. `D`: push `2 * top`.
5. `+`: pop the top, peek the next one, push the sum, then push the top back.
6. Finally, add up all scores left in the stack.

Dry run for `["5","2","C","D","+"]`:
```
5 -> [5]
2 -> [5, 2]
C -> [5]
D -> [5, 10]
+ -> [5, 10, 15]
Sum = 30
```

# Complexity
- Time complexity: `O(n)`
- Space complexity: `O(n)`
