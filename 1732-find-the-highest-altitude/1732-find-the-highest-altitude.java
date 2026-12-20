class Solution {
    public int largestAltitude(int[] gain) {
        int[] prefix=new int[gain.length];
        int sum=0;
        for(int i=0;i<gain.length;i++){
            sum+=gain[i];
            prefix[i]=sum;
        }
        int max=Integer.MIN_VALUE;
        for(int p:prefix) {
            if(max<p){
                max=p;
            }
        };
        if(max<0) return 0;
        System.out.print(max);
        return max;
    }
}