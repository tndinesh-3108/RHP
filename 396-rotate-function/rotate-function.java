class Solution {
    public int maxRotateFunction(int[] nums) {
        int N = nums.length,sum = 0;
        long finval = 0, result = 0;
        for(int i=0;i<N;i++){
            sum+=nums[i];
            finval+=(i*nums[i]);
        }
        result = finval;
        for(int li=N-1;li>=0;li--){
            finval = finval - (nums[li]*(N-1)) + (sum - nums[li]);
            result = Math.max(result, finval);
        }
        return (int)result;
    }
}