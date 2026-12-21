class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int sum=digitSum(nums[i]);
            if(i==sum) return i;
        }
        return -1;
    }
    static int digitSum(int x){
        int sum=0;
        while(x!=0){
            int dig=x%10;
            sum+=dig;
            x/=10;
        }
        return sum;
    }
}