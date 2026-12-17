class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int finalarea = 0;
        while(left < right){
            int width = right - left;
            int minh = Math.min(height[left], height[right]);
            int area = width*minh;
            finalarea = Math.max(finalarea, area);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return finalarea;
    }
}