class Solution {
    public int differenceOfSums(int n, int m) {
        int dSum=0;
        int ndSum=0;
        for(int i=1;i<=n;i++){
            if(i%m==0) dSum+=i;
            else ndSum+=i;
        }
        return ndSum-dSum;
    }
}