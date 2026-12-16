class Solution {
    public int maximalRectangle(char[][] matrix) {
        return solve(matrix);
    }

    private int solve(char[][] matrix) {
        int n = matrix[0].length;

        int res = 0;
        int[] arr = new int[n];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0) 
                    arr[j] = (int) (matrix[i][j] - '0');
                else 
                    arr[j] = matrix[i][j] == '0' ? 0 : arr[j] + 1; 
            }
            int op = maximumArea(arr);
            res = Math.max(res, op);
            System.out.println(op);
        }
        return res;
    }

    private int maximumArea(int[] arr) {
        int[] prev = previousSmaller(arr);
        int[] next = nextSmaller(arr);

        int res = 0;
        for (int i = 0; i < arr.length; i++) {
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