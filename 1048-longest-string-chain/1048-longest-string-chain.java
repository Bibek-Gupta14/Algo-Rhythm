class Solution {
    public int longestStrChain(String[] words) {
        int dp[] = new int[words.length];
        int max = 1;

        //base case
        Arrays.fill(dp, 1);

        Arrays.sort(words, Comparator.comparingInt(String::length));

        for(int i=1; i<words.length; i++) {
            for(int j=0; j<i; j++) {
                if(isPredecessor(words[j], words[i])) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    max = Math.max(max, dp[i]);
                }
            }
        }
        return max;
    }

    public boolean isPredecessor(String first, String second) {
        int m = first.length();
        int n = second.length();

        if(m >= n || n - m != 1) return false;

        int i=0, j=0;
        while(i<m && j<n) {
            if(first.charAt(i) == second.charAt(j)) {
                i++;
                j++;
            } else {
                j++;
            }
        }

        return i == m;
    }
}