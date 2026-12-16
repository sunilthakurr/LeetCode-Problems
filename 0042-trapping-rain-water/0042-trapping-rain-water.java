class Solution {
    public int trap(int[] height) {
        return solve(height);
    }

    private int solve(int[] arr) {
        int n = arr.length;
        int[] leftMax = leftMaximum(arr);
        int[] rightMax = rightMaximum(arr);

        int res = 0;
        for (int i = 0; i < n; i++) {
            int temp = Math.min(leftMax[i], rightMax[i]);
            if (temp > arr[i]) {
                res += temp - arr[i];
            }
        }
        return res;
    }

    private int[] rightMaximum(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];

        for (int i = n - 2; i >= 0; i--) {
            res[i] = Math.max(res[i + 1], arr[i + 1]);
        }
        return res;
    }

    private int[] leftMaximum(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];

        for (int i = 1; i < n; i++) {
            res[i] = Math.max(res[i - 1], arr[i - 1]);
        }
        return res;
    }
}