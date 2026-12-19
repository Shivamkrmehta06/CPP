class Solution {
    public String defangIPaddr(String address) {
        String ans="";
        for(int i=0;i<address.length();i++){
            char x = address.charAt(i);
            if(x!='.'){
                ans+=x;
            }else{
                ans+="[.]";
            }
        }
        System.out.println(ans);
        return ans;
    }
}