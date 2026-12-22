class Solution {
public:
    string reversePrefix(string s, int k) {
        string ans="";
        string rev="";
        for(int i=0;i<k;i++){
            rev+=s[i]; 
        }
        reverse(rev.begin(),rev.end());
        ans+=rev+s.substr(k);
        return ans;
    }
};