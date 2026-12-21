class Solution {
    public int minElement(int[] nums) {
        // int[] ans=new int[nums.length];
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int sum=digitSum(nums[i]);
            if(sum<ans){
                ans=sum;
            }
        }
        return ans;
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