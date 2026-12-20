class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            int val=verifyWord(words[i],x);
            if(val==1) ans.add(i);
        }
        return ans;
    }
    static int verifyWord(String s,char x){
       for(int i=0;i<s.length();i++){
        char xia=s.charAt(i);
        if(x==xia) return 1;
       }
       return 0;
    }
}