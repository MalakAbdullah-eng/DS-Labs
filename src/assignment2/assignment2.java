

import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;


    public class assignment2 {

        public static String reverseStack(String str) {

            Stack<Character> stack = new Stack<>();

            for (int i = 0; i < str.length(); i++) {
                stack.push(str.charAt(i));
            }

            String result = "";

            while (!stack.isEmpty()) {
                result += stack.pop();
            }

            return result;
        }

        // 3
        public static String reverseQ(String str) {

            Stack<Character> stack = new Stack<>();

            for (int i = 0; i < str.length(); i++) {
                stack.push(str.charAt(i));
            }

            String result = "";

            while (!stack.isEmpty()) {
                result += stack.pop();
            }

            return result;
        }


//5

        public static Queue<Integer> mergeQueues(
                Queue<Integer> q1,
                Queue<Integer> q2) {

            Queue<Integer> result = new LinkedList<>();

            while (!q1.isEmpty() && !q2.isEmpty()) {

                if (q1.peek() <= q2.peek()) {
                    result.add(q1.remove());
                } else {
                    result.add(q2.remove());
                }
            }

            while (!q1.isEmpty()) {
                result.add(q1.remove());
            }

            while (!q2.isEmpty()) {
                result.add(q2.remove());
            }

            return result;
        }
    }

