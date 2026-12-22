class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        if(mp.size()<=k) return 0;
        int count=0;
        while(mp.size()>k){
            char minChar=' ';
            int minFreq=Integer.MAX_VALUE;
            for(Map.Entry<Character,Integer> x:mp.entrySet()){
                if(x.getValue()<minFreq){
                    minFreq=x.getValue();
                    minChar=x.getKey();
                }
            }
            count+=minFreq;
            mp.remove(minChar);
        }
        return count;
    }
}