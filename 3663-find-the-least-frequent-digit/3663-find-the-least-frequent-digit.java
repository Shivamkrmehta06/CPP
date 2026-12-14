class Solution {
    public int getLeastFrequentDigit(int n) {
        Map<Integer,Integer> mp=new HashMap<>();
        while(n!=0){
            int digit=n%10;
            mp.put(digit,mp.getOrDefault(digit,0)+1);
            n=n/10;
        }
        int ans=Integer.MAX_VALUE;
        int minfreq=Integer.MAX_VALUE;
        for(Map.Entry<Integer,Integer> x:mp.entrySet()){
            int digit=x.getKey();
            int freq=x.getValue();
            if(freq<minfreq||(freq==minfreq&&ans>digit)){
                ans=digit;
                minfreq=freq;
            }
        }
        //System.out.println(ans);
        return ans;
    }
}