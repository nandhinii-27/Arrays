class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
        int [][] ans = new int [m][n];
        int n1 = original.length;
        int total_ele = m*n;
        if(total_ele != n1){
            return new int [][]{};
        }
        for(int i=0;i<n1;i++){
           int row = i/n;
           int col = i%n;
           if(row<m && col<n){
             ans[row][col] = original[i];
           }
        }
        return ans;   
    }
}