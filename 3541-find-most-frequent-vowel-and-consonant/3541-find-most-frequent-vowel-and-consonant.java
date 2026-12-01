class Solution {
    public int maxFreqSum(String s) {
        Map<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            mp.put(c,mp.getOrDefault(c,0)+1);
        }
        int maxVowel=0;
        int maxCons=0;
        for(Map.Entry<Character,Integer> x:mp.entrySet()){
            char c=x.getKey();
            int freq=x.getValue();
            if(c=='a'||c=='i'||c=='e'||c=='o'||c=='u'){
                maxVowel=Math.max(maxVowel,freq);
            }else{
                maxCons=Math.max(maxCons,freq);
            }
        }
        // System.out.println(maxVowel+"\n"+maxCons);
        return maxVowel+maxCons;
    }
}