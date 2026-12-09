class Solution {
    public boolean isPalindrome(String s) {
        String ns = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        char[] ch = ns.toCharArray();
        int lt = 0;
        int rt = ch.length - 1;
        while(lt<rt){
            if(ch[lt]==ch[rt]){
                lt++;
                rt--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}