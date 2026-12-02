class Solution {
    public int sumOfUnique(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        int sum = 0;
        for(int num:nums){
            if(map.getOrDefault(num,0)==1){
                sum += num;
            }
        }
        return sum;
    }
}