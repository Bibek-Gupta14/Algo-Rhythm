class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int dp[] = new int[n + 1];

        dp[0] = 1;
        dp[1] = (s.charAt(0) == '0') ? 0 : 1;

        for (int i = 2; i <= n; i++) {
            // int first_digit = Integer.valueOf(s.substring(i - 1, i)); // this gives the single digit (eg: 2)
            if (s.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            } 
            int second_digit = Integer.valueOf(s.substring(i - 2, i)); // this gives the two digits (eg: 22)

            if (second_digit >= 10 && second_digit <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }
}