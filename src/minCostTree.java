public class minCostTree {
    public static int mctFromLeafValues(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n][n];
        int[][] max = new int[n][n];

        for (int i = 0; i < n; i++) {
            max[i][i] = arr[i];
            for(int j=i+1;j<n;j++){
                max[i][j]=Math.max(max[i][j-1], arr[j]);
            }
        }

        for (int len = 2; len <= n; len++) {
            for (int i1 = 0; i1 <= n - len; i1++) {
                int j = i1 + len - 1;
                dp[i1][j] = Integer.MAX_VALUE;
                for (int k = i1; k < j; k++) {
                    int cost = dp[i1][k] + dp[k + 1][j] + max[i1][k] * max[k + 1][j];
                    dp[i1][j] = Math.min(dp[i1][j], cost);
                }
            }
    }
        return dp[0][n - 1];
}

    public static void main(String[] args) {
        int[] arr = {6, 2, 4};
        int result = mctFromLeafValues(arr);
        System.out.println("Minimum Cost Tree From Leaf Values: " + result);
    }
}

