class Solution {
    public int lengthOfLongestSubstring(String s) {
        int si = 0, ei = 0, res = 0;
        int[] freq = new int[255];

        while (ei < s.length()) {
            char ch = s.charAt(ei);
            freq[ch] += 1;
            ++ei;

            while (freq[ch] > 1) {
                char prev = s.charAt(si);
                freq[prev] -= 1;
                si += 1;
            }
            res = Math.max(res, ei - si);
        }
        return res;
    }
}