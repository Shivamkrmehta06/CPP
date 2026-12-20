class Solution {
    public int scoreOfString(String s) {
        Map<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            int x=(int) s.charAt(i);
            mp.put(s.charAt(i),mp.getOrDefault(0,x));
        }
        int ans=0;
        for(int i=0;i<s.length()-1;i++){
            int ops=Math.abs(mp.get(s.charAt(i))-mp.get(s.charAt(i+1)));
            ans+=ops;
        }
        return ans;
    }
}