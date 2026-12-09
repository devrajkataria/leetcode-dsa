# Queue

A queue is a linear data structure that follows **FIFO** (First In, First Out). The element added first is the first one to be removed.

Think of a line at a ticket counter: the person who came first is served first.

## Core Operations

| Operation | What it does | Time |
|-----------|--------------|------|
| `offer(x)` | Add element at the back | O(1) |
| `poll()` | Remove and return front element | O(1) |
| `peek()` | Look at front element without removing | O(1) |
| `isEmpty()` | Check if queue is empty | O(1) |

## Java Quick Reference

```java
Queue<Integer> queue = new ArrayDeque<>();

queue.offer(10);          // add at back
int front = queue.peek(); // look at front
queue.poll();             // remove front
queue.isEmpty();          // check empty
```

## Solved Problems

| # | Problem | Difficulty | Pattern | Solution |
|---|---------|------------|---------|----------|
| | | | | |
