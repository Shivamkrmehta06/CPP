class Solution {
    public int[] concatWithReverse(int[] nums) {
        int[] ans=new int[2*nums.length];
        int i=0,mai=0;
        while(i<nums.length){
            ans[mai++]=nums[i++];
        }
        int j=nums.length-1;
        while(j>=0){
            ans[mai++]=nums[j--];
        }
        return ans;
    }
}