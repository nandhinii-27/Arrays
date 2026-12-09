class Solution {
    public int minSetSize(int[] arr) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int sum = 0;
        int [] a = new int [map.size()];
        int k=0;
        for(int num:map.values()){
            a[k++] = num;
        }
        Arrays.sort(a);
        int l=0;
        int r=map.size()-1;
        while(l<r){
            int temp = a[l];
            a[l] = a[r];
            a[r] = temp;
            l++;
            r--;
        }
        int count = 0;
        for(int i=0;i<a.length;i++){
            if(a[i]>=n/2){
                return 1;
            }
            else{
               sum += a[i];
               count++;
               if(sum>=n/2){
                  break;
               }
            }
        }
        return count;
    }
}