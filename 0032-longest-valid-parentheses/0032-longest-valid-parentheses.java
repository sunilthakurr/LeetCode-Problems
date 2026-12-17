class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.add(-1);

        int res = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                st.add(i);
            } else {
                st.pop();
                if (st.isEmpty()) {
                    st.add(i);
                }
                res = Math.max(res, i - st.peek());
            }
        }
        return res;
    }
}