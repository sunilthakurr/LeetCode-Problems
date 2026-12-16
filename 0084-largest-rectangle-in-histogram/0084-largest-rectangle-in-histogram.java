class Solution {
    public int largestRectangleArea(int[] heights) {
        return solve(heights);
    }

    private int solve(int[] arr) {
        int n = arr.length;
        int[] prev = previousSmaller(arr);
        int[] next = nextSmaller(arr);

        // System.out.println(Arrays.toString(prev));
        // System.out.println(Arrays.toString(next));

        int res = 0;
        for (int i = 0; i < n; i++) {
            res = Math.max(res, (next[i] - prev[i] - 1) * arr[i]);
        }
        return res;
    }

    private int[] nextSmaller(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
               res[i] = n; 
            } else {
                res[i] = st.peek();
            }
            st.add(i);
        }
        return res;
    }

    private int[] previousSmaller(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();
            }
            st.add(i);
        }
        return res;
    }
}  