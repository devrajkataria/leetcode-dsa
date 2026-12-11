# 735. Asteroid Collision

**Difficulty:** Medium | **Topic:** Stack | [Problem Link](https://leetcode.com/problems/asteroid-collision/) | [Code](./Solution.java)

# Intuition
Asteroids only collide when a right-moving one (positive) is **directly followed** by a left-moving one (negative). Two asteroids moving the same way never meet, and a left-mover followed by a right-mover move apart. So I only need to look at the most recent right-moving asteroid still alive. That is the top of a stack.

# Approach
1. Go through the asteroids from left to right and keep a stack of survivors.
2. For the current asteroid `ast`, a collision happens only while the stack top is positive and `ast` is negative.
3. Compare sizes:
   - `|ast|` > top: the top explodes, pop it and keep checking the next top.
   - `|ast|` == top: both explode, pop the top and drop `ast`.
   - `|ast|` < top: `ast` explodes, drop it.
4. If `ast` survived (no collision, or it destroyed everything in its way), push it.
5. The stack holds the answer, from bottom to top.

Dry run for `[10, 2, -5]`:
```
10 -> push                         stack: [10]
2  -> push                         stack: [10, 2]
-5 -> top 2 < 5, pop 2             stack: [10]
   -> top 10 > 5, -5 explodes      stack: [10]
Answer: [10]
```

# Complexity
- Time complexity: `O(n)`, each asteroid is pushed and popped at most once
- Space complexity: `O(n)`
