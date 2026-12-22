class Solution {
    public int minDeletion(String s, int k) {
        return solve(s, k);
    }

    private int solve(String s, int k) {
        int[] freq = new int[26];
        
        int uniqueCharacters = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (freq[ch - 'a'] == 0) {
                ++uniqueCharacters;
            }
            freq[ch - 'a']++;
        }

        if (uniqueCharacters <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int res = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                res += freq[i];
                uniqueCharacters -= 1;
            }
            if (uniqueCharacters <= k) {
                break;
            }
        }
        return res;
    }
}