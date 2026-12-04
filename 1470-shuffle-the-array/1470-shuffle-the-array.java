class Solution {
    public int[] shuffle(int[] nums, int n) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        int k1 = 0;
        int k2 = 0;
        int [] ans = new int [2*n];
        for(int i=0;i<n;i++){
            l1.add(nums[i]);
        }
        for(int i=n;i<2*n;i++){
            l2.add(nums[i]);
        }
        for(int i=0;i<2*n;i++){
            if(i%2==0){
                ans[i] = l1.get(k1);
                k1++;
            }
            else{
                ans[i] = l2.get(k2);
                k2++;
            }
        }
        return ans;
    }
}