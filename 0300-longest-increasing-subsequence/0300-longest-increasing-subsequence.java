class Solution {
    // public int lengthOfLIS(int[] arr) {
    //     int n = arr.length;
    //     int dp[][] = new int[n+1][n+2];
    //     for(int rows[] : dp) Arrays.fill(rows,-1);
    //      return slove(0,-1,dp,arr);
    // }
    // public int slove(int i ,int p,int dp[][],int arr[]){
    //     if(i==arr.length) return 0;
    //     if(dp[i][p+1]!=-1) return dp[i][p+1];
    //     int not_take = slove(i+1,p,dp,arr);
    //     int take =0;
    //     if(p==-1 || arr[i]>arr[p] ) take =1+slove(i+1,i,dp,arr);
    //     return dp[i][p+1] = Math.max(take,not_take);
    // }
    public int lengthOfLIS(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int ans = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
