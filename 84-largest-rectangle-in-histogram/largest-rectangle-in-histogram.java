class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int maxi = 0;
        int n = heights.length;
        for(int i=0;i<=n;i++){
            while(!s.isEmpty() && (i==n || heights[s.peek()] > heights[i])){
                int h = heights[s.peek()];
                s.pop();
                int width = 0;
                if(s.isEmpty()){
                    width = i;
                }
                else{
                    width = i - s.peek() - 1;
                }
                maxi = Math.max(maxi, h*width);
            }
            if(i<n){
                s.push(i);
            }
        }
        return maxi;
    }
}