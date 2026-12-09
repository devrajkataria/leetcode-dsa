// 682. Baseball Game
// https://leetcode.com/problems/baseball-game/

class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String op : operations) {
            if (op.equals("C")) {
                stack.pop();
            } else if (op.equals("D")) {
                stack.push(2 * stack.peek());
            } else if (op.equals("+")) {
                int last = stack.pop();
                int sum = last + stack.peek();
                stack.push(last);
                stack.push(sum);
            } else {
                stack.push(Integer.parseInt(op));
            }
        }

        int result = 0;
        for (int score : stack) {
            result += score;
        }
        return result;
    }
}
