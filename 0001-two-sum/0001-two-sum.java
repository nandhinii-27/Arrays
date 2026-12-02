class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        int [] res = new int[2];
        for(int i=0;i<n;i++){
            int need = target-nums[i];
            if(map.containsKey(need)){
               res[0] = i;
               res[1] = map.get(need);
               return res;
            }
            map.put(nums[i],i);
        }
        return  new int[]{-1,-1};
    }
}