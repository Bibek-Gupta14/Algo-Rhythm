class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length, length = 0;
        int dp[] = new int[n];

        // base case initialise
        Arrays.fill(dp, 1); // every single element is a subsequence in itself

        if(n < 2) return 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);     // add +1 to count its length upto that i'th index
                }
            }
            length = Math.max(length, dp[i]);
        }

        return length;
    }
}