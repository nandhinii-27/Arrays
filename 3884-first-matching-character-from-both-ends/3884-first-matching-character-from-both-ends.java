class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            char t1 = s.charAt(i);
            char t2 = s.charAt(n-i-1);
            if(t1==t2){
                ans = Math.min(i,ans);
            }
        }
        if(ans != Integer.MAX_VALUE){
            return ans;
        }
        else{
            return -1;
        }
        
    }
}