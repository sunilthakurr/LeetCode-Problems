class Solution {
    public long subArrayRanges(int[] nums) {
        return solve(nums);
    }

    private long solve(int[] nums) {
        int n = nums.length;

        long res = 0;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                min = Math.min(nums[j], min);
                max = Math.max(nums[j], max);

                // System.out.println(max+" "+min);
                res += (max - min);
            }
            min = Integer.MAX_VALUE;
            max = Integer.MIN_VALUE;
        }
        return res;
    }
}