class Solution {
    public int findNonMinOrMax(int[] arr) {
        int n = arr.length;
        if(n==2) return -1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int maxIdx = -1;
        int minIdx = -1;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max = arr[i];
                maxIdx = i;
            }
            if(arr[i]<min){
                min = arr[i];
                minIdx = i;
            }
        }
        for(int i=0;i<n;i++){
            if(i!=maxIdx && i!=minIdx) return arr[i];
        }
        return -1;
    }
}