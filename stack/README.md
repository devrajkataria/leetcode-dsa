# Stack

A stack is a linear data structure that follows **LIFO** (Last In, First Out). The element added last is the first one to be removed.

Think of a pile of plates: you add a plate on top and remove a plate from the top.

## Core Operations

| Operation | What it does | Time |
|-----------|--------------|------|
| `push(x)` | Add element on top | O(1) |
| `pop()` | Remove and return top element | O(1) |
| `peek()` | Look at top element without removing | O(1) |
| `isEmpty()` | Check if stack is empty | O(1) |

## Java Quick Reference

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);         // add on top
int top = stack.peek(); // look at top
stack.pop();            // remove top
stack.isEmpty();        // check empty
```

> Prefer `ArrayDeque` over the legacy `Stack` class in Java.

## When to Think "Stack"

- Matching or nesting (brackets, tags)
- Need the most recent unresolved item (undo, backtracking)
- "Next greater / smaller element" type problems (monotonic stack)
- Evaluating or converting expressions
- Replacing recursion with an explicit stack (DFS)

## Common Patterns

1. **Matching pairs:** push opening, pop on closing
2. **Monotonic stack:** keep the stack increasing or decreasing to find next greater/smaller
3. **Stack with extra info:** store index or pair instead of only the value
4. **Simulation:** process input left to right and undo or merge using the top

## Solved Problems

| # | Problem | Difficulty | Pattern | Solution |
|---|---------|------------|---------|----------|
| 682 | [Baseball Game](https://leetcode.com/problems/baseball-game/) | Easy | Simulation with stack | [Notes](./baseball-game/README.md) · [Code](./baseball-game/Solution.java) |
| 735 | [Asteroid Collision](https://leetcode.com/problems/asteroid-collision/) | Medium | Collision simulation with stack | [Notes](./asteroid-collision/README.md) · [Code](./asteroid-collision/Solution.java) |
