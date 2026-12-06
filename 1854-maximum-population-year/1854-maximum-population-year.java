class Solution {
    public int maximumPopulation(int[][] logs) {
        int m = logs.length;
        int n = logs[0].length;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<m;i++){
            if(min>logs[i][0]){
                min = logs[i][0];
            }
            if(max<logs[i][1]){
                max = logs[i][1];
            }
        }
        int ans = Integer.MAX_VALUE;
        int maxCount = Integer.MIN_VALUE;
        for(int i=min;i<max;i++){
            int count = 0;
            for(int j=0;j<m;j++){
                if(i>=logs[j][0] && i<logs[j][1]){
                    count++;
                }
            }
            if(maxCount<count){
                maxCount = count;
                ans = i;
            }
        }
        return ans;
    }
}