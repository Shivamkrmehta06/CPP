class Solution {
    public boolean checkPrimeFrequency(int[] nums) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        boolean ans=false;
        for(Map.Entry<Integer,Integer> x:mp.entrySet()){
ans=ans||verifyPrime(x.getValue());
        }
        System.out.println(ans);
return ans; //        return true;
    }
    static boolean verifyPrime(int n){
        if(n<2) return false;
        boolean[] isPrime=new boolean[n+1];
        Arrays.fill(isPrime,true);
        if(n>=0) isPrime[0]=false;
        if(n>=1) isPrime[1]=false;
        for(int i=2;i*i<=n;i++){
            if(isPrime[i]){
                for(int j=i*i;j<=n;j+=i){
                    isPrime[j]=false;
                }
            }
        }
        return isPrime[n];
    }
}