import java.util.*;
class Solution {
    public int singleNumber(int[] nums) {
        int i;
        int n = nums.length;
        int ans=0;
        for(i=0;i<n;i++){
            ans = ans^nums[i];
        }
        return ans;
    }
}