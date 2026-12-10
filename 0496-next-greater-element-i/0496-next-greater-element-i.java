class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans=new int[nums1.length];
        Arrays.fill(ans,-1);
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            mp.put(nums2[i],i);
        }
        for(int i=0;i<nums1.length;i++){
            int startIndex=mp.get(nums1[i]);
            for (int j = startIndex + 1; j < nums2.length; j++) {
                if (nums2[j] > nums1[i]) {
                    ans[i] = nums2[j];
                    break;
                }
            }
        }
        // for(int x:ans) System.out.print(x+" ");
        return ans;
    }
}