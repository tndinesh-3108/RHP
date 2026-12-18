class Solution {
    public int trap(int[] height) {
        int water = 0;
        int lt = 0;
        int rt = height.length-1;
        int ltmax = 0;
        int rtmax = 0;
        while(lt<rt){
            if(height[lt] <= height[rt]){
                if(ltmax < height[lt])
                    ltmax = height[lt];
                else
                    water += ltmax - height[lt];
                lt++;
            }
            else{
                if(rtmax < height[rt])
                    rtmax = height[rt];
                else
                    water += rtmax-height[rt];
                rt--;
            }
        }
        return water;
    }
}