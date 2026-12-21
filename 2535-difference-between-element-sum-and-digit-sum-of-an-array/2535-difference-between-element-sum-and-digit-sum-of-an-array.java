class Solution {
    public int differenceOfSum(int[] nums) {
        int result=elementSum(nums)-digitSum(nums);
        return result;
    }
    static int digitSum(int[] nums){
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=sumX(nums[i]);
        }
        return sum;
    }
    static int sumX(int n){
        int sum=0;
        while(n!=0){
            int dig=n%10;
            sum+=dig;
            n/=10;
        }
        return sum;
    }
    static int elementSum(int[] nums){
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        return sum;
    }
}