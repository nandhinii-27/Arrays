class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length;
        int [] expected =  Arrays.copyOf(heights,n);
        Arrays.sort(expected);
        int i=0;
        int count = 0;
        while(i<n){
            if(expected[i] != heights[i]){
                count++;
            }
            i++;
        }
        return count;
    }
}