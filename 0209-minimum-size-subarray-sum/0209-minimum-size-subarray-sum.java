class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int si = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            while (sum >= target) {
                res = Math.min(res, i - si + 1);
                sum -= nums[si];
                si += 1;
            }
        }
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}