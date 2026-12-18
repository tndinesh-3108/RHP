class Solution {
    public int func(int[] nums, int a,int b){
        int n=nums.length;
        if (a == b) return nums[a];
        int[] dp = new int[n]; 
        dp[a]=nums[a];
        dp[a+1]=Math.max(nums[a],nums[a+1]);
        for(int i=a+2;i<=b;i++){
            dp[i]=Math.max(dp[i-1],nums[i]+dp[i-2]);
        }
        return dp[b];
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(func(nums,0,n-2),func(nums,1,n-1));
    }
};