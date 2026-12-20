class Solution {
    public int alternatingSum(int[] nums) {
        int i=0,j=1;
        int ans=0;
        if(nums.length==1) return nums[0];
        while(i<nums.length&&j<nums.length){
            int x=difference(nums[i],nums[j]);
            i+=2;
            j+=2;
            ans+=x;
        }
        if(i<nums.length) ans+=nums[i];
        System.out.println(ans);
        return ans;
    }
    static int difference(int x,int y) {
        return x-y;
    }
}