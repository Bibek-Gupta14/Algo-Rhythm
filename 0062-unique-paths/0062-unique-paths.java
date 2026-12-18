class Solution {
    public int uniquePaths(int m, int n) {
        int dp[] = new int[n];

        //base cases - the 0th row & col will be 1 (as there is only 1 way to go there, either -> or ↓)
        Arrays.fill(dp, 1);

        for(int i=1; i<m; i++) {
            for(int j=1; j<n; j++) {
                dp[j] += dp[j-1];
            }
        }

        return dp[n-1];
    }
}

//  ------------------- SC = O(n^2) -----------------

// class Solution {
//     public int uniquePaths(int m, int n) {
//         int dp[][] = new int[m][n];

//         //base cases - the 0th row & col will be 1 (as there is only 1 way to go there, either -> or ↓)
//         for(int i=0; i<m; i++) {
//             dp[i][0] = 1;
//         }
        
//         for(int j=0; j<n; j++) {
//             dp[0][j] = 1;
//         }


//         for(int i=1; i<m; i++) {
//             for(int j=1; j<n; j++) {
//                 dp[i][j] = dp[i-1][j] + dp[i][j-1];
//             }
//         }

//         return dp[m-1][n-1];
//     }
// }

