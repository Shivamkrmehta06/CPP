class Solution {
    public int minOperations(int[] nums, int k) {
        int count=0;
        for(int x:nums){
            if(k>x) count++;
        }
        return count;
    }
}