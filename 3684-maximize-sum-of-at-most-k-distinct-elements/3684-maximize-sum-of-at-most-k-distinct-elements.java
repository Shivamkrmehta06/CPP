class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        Arrays.sort(nums);
        TreeSet<Integer> s=new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            s.add(nums[i]);
        }
        int i=0;
        int size=Math.min(k,s.size());
        int[] ans=new int[size];
        for(Integer x:s.descendingSet()) {
            if(i<size){
                ans[i++]=x;
            }else break;
        };
        return ans;
    }
}