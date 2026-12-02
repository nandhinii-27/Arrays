class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int sum = 0;
        int r = 0;
        int c = 0;
        while(r<n &&c<n){
            sum += mat[r][c];
            r++;
            c++;
        }
        int j = n-1;
        if(j==0) return sum;
        sum += mat[0][j];
        for(int i=1;i<n;i++){
            j--;
            if(i==j) continue;
            sum += mat[i][j];
        }
        return sum;
    }
}