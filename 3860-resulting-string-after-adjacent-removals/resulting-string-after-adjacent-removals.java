class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (!stack.isEmpty()) {
                char top = stack.peek();
                int diff = Math.abs(curr - top);
                if (diff == 1 || diff == 25) {
                    stack.pop();
                    continue;
                }
            }
            stack.push(curr);
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : stack) {
            sb.append(ch);
        }
        return sb.toString();
    }
}