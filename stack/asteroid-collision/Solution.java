// 735. Asteroid Collision
// https://leetcode.com/problems/asteroid-collision/

import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for(int ast : asteroids){
           boolean flag = true;

            while(!stack.isEmpty() && stack.peek() >0 && ast < 0 ){
                if(Math.abs(ast) > stack.peek()){
                    stack.pop();
                }
                else if (Math.abs(ast) == stack.peek()){
                    stack.pop();
                    flag = false;
                    break;
                }
                else{
                    flag = false; break;
                }
            }

            if(flag){
                stack.push(ast);
            }

        }

        int[] result = new int[stack.size()];

        for(int i = result.length-1 ; i >=0 ; i--){
            result[i] = stack.pop();
        }
        return result;
    }
}

