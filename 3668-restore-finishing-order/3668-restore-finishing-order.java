class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<friends.length;i++){
            mp.put(friends[i],mp.getOrDefault(friends[i],0)+1);
        }
        int[] ans=new int[friends.length];
        int i=0;
        for(int x:order){
            if(mp.containsKey(x)){
                ans[i]=x;
                i++;
            }
        }
        return ans;
    }
}