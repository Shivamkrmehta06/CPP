class Solution {
    public int earliestTime(int[][] tasks) {
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<tasks.length;i++){
            int sum=0;
            for(int j=0;j<tasks[i].length;j++){
                sum+=tasks[i][j];
            }
            if(sum<ans) ans=sum;
        }
        System.out.println(ans);
        return ans;
    }
}