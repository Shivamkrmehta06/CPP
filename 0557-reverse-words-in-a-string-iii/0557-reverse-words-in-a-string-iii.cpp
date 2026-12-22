class Solution {
public:
    string reverseWords(string s) {
        string ans="";
        string x="";
        for(int i=0;i<s.length();i++){
            if(s[i]==' '){
                reverse(x.begin(),x.end());
                ans+=x;
                ans+=' ';
                x.clear();
            }else{
                x+=s[i];
            }
        }
        reverse(x.begin(),x.end());
        ans+=x;
        return ans;
    }
};