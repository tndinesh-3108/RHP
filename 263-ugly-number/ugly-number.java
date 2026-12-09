class Solution {
    public boolean isUgly(int n) {
        if(n<=0) return false;
        int[] prifac = {2,3,5};
        for(int v : prifac){
            while(n%v==0){
                n/=v;
            }
        }
        if(n==1){
            return true;
        }
        else{
            return false;
        }
    }
}