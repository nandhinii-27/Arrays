class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int maxLen = 0;
        int len = 0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
               len++;
               if(len>maxLen){
                maxLen = Math.max(maxLen,len);
               }
            }
            else{
                len = 0;
            }
        }
        return maxLen;
    }
}