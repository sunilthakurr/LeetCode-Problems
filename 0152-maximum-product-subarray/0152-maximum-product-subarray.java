class Solution {
    public int maxProduct(int[] nums) {
        return solve(nums);
    }

    private int solve(int[] nums) {
        int leftMax = 1, rightMax = 1, maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (leftMax == 0) leftMax = 1;
            if (rightMax == 0) rightMax = 1;
            leftMax *= nums[i];
            rightMax *= nums[nums.length - 1 - i];
            maxProduct = Math.max(maxProduct, Math.max(leftMax, rightMax));
        }
        return maxProduct;
    }
}