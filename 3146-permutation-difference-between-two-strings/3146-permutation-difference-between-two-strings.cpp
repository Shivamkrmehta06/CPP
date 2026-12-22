class Solution {
public:
    int findPermutationDifference(string s, string t) {
        unordered_map<char,int> mp;
        unordered_map<char,int> mp2;
        for(int i=0;i<s.length();i++){
            mp[s[i]]=i;
        }
        for(int i=0;i<t.length();i++){
            mp2[t[i]]=i;
        }
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum+=abs(mp[s[i]]-mp2[s[i]]);
        }
        return sum;
    }
};