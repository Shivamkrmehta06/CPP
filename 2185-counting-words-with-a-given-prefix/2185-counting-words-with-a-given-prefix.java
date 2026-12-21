class Solution {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        for(int i=0;i<words.length;i++){
            count+=solve(words[i],pref);
        }
        return count;
    }
    static int solve(String host,String target){
        for(int i=0;i<=host.length()-target.length();i++){
            String s="";
            for(int j=0;j<target.length();j++){
                s+=host.charAt(j);
            }
            if(s.equals(target)) return 1;
        }
        return 0;
    }
}