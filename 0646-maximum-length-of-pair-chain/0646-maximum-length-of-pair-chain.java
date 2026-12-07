class Solution {
    public int findLongestChain(int[][] pairs) {
        int dp[] = new int[pairs.length];
        int max = 0;

        //base case initialisation
        Arrays.fill(dp, 1);

        //sort the pairs in increasing order to ensure they in order (based on the 1st elem of each pair [0])
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 1; i < pairs.length; i++) {
            for (int j = 0; j < i; j++) {
                if (pairs[i][0] > pairs[j][1]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    max = Math.max(max, dp[i]);
                }
            }
        }
        return dp[pairs.length - 1];
    }
}