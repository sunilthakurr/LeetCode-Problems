class Solution {
    public int secondHighest(String s) {
        return solve(s);
    }

    private int solve(String str) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                int digit = (int) (ch - '0');

                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } else if (digit > secondLargest && digit != largest) {
                    secondLargest = digit;
                }
            }
        }
        return secondLargest;
    }
}