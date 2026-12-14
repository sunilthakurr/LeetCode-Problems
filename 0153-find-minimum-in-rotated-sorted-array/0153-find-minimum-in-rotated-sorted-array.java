class Solution {
    public int findMin(int[] nums) {
        return solve(nums);
    }

    private int solve(int[] nums) {
        int n = nums.length;

        int si = 0, ei = nums.length - 1;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;

            if (nums[si] <= nums[ei]) {
                return nums[si];
            }
            
            if (nums[si] <= nums[mid]) {
                si = mid + 1;
            } else {
                ei = mid;
            }
        }
        return -1;
    }
}