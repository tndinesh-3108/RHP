class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int R = nums1.length, C = nums2.length;
        int dp[][] = new int[R+1][C+1];
        int maxLen = 0;
        for(int row = 1; row<=R; row++){
            for(int col = 1; col<=C; col++){
                if(nums1[row-1]==nums2[col-1]){
                    dp[row][col] = 1 + dp[row-1][col-1];
                    maxLen = Math.max(maxLen, dp[row][col]);
                }
            }
        }
        return maxLen;
    }
}