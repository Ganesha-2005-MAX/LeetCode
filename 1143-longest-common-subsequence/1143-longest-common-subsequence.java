class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        // int m = text1.length();
        // int n = text2.length();
        // int dp[][] = new int[m+1][n+1];
        // for(int i =1;i<=m;i++){
        //     for(int j =1;j<=n;j++){
        //         if(text1.charAt(i-1)==text2.charAt(j-1)){
        //             dp[i][j]= 1+dp[i-1][j-1];
        //         }else{
        //             dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
        //         }
        //     }
        // } 
        // return dp[m][n];
        int s1 = text1.length();
        int s2 = text2.length();
        int dp[][] = new int[s1+1][s2+1];
        for(int rows[] : dp) Arrays.fill(rows,-1);
        return slove(text1,text2,s1,s2,dp);
    }
    public int slove(String text1,String text2,int s1,int s2,int dp[][]){
        if(s1==0 || s2==0) return 0;
        if(dp[s1][s2] != -1) return dp[s1][s2];
        if(text1.charAt(s1-1)==text2.charAt(s2-1)) dp[s1][s2]= 1+slove(text1,text2,s1-1,s2-1,dp);
        else dp[s1][s2]=Math.max(slove(text1,text2,s1-1,s2,dp),slove(text1,text2,s1,s2-1,dp));
        return dp[s1][s2];
    }
}