class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        int count = 0;
        for(int i=0;i<n-1;i++){
           int diff = nums[i+1]-nums[i];
           for(int j=i+2;j<n;j++){
            int t = nums[j]-nums[j-1];
            if(diff==t){
                count++;
            }
            else{
                break;
            }
           }
        }
        return count;
    }
}