class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        return solve(str1, str2);
    }

    private String solve(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        
        int idx1 = n, idx2 = m;
        while (idx1 > 0 && idx2 > 0) {
            if (s1.charAt(idx1 - 1) == s2.charAt(idx2 - 1)) {
                sb.append(s1.charAt(idx1 - 1));
                --idx1;
                --idx2;
            } else if (dp[idx1 - 1][idx2] > dp[idx1][idx2 - 1]) {
                --idx1;
            } else {
                --idx2;
            }
        }
        String lcs = sb.reverse().toString();
        System.out.println(lcs);

        idx1 = 0;
        idx2 = 0;
        int idx = 0;

        StringBuilder res = new StringBuilder();
        while (idx < lcs.length()) {

                if (s1.charAt(idx1) == s2.charAt(idx2) && s1.charAt(idx1) == lcs.charAt(idx)) {
                    res.append(lcs.charAt(idx));
                    ++idx;
                    ++idx1;
                    ++idx2;
                    continue;
                }
                
                while (s1.charAt(idx1) != lcs.charAt(idx)) {
                    res.append(s1.charAt(idx1));
                    ++idx1;
                }

                while (s2.charAt(idx2) != lcs.charAt(idx)) {
                    res.append(s2.charAt(idx2));
                    ++idx2;
                }
        }

        while (idx1 < n) {
            res.append(s1.charAt(idx1));
            ++idx1;
        }

        while (idx2 < m) {
            res.append(s2.charAt(idx2));
            ++idx2;
        }

        return res.toString();
    }
}