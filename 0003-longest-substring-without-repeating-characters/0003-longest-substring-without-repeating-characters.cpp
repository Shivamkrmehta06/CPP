class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        unordered_map<int,int> ump;
        int maxi=0,left=0;
        for(int right=0;right<s.length();right++){
            while(ump[s[right]]>0){
                ump[s[left]]--;
                left++;
            }
            ump[s[right]]++;
            maxi=max(maxi,right-left+1);
        }
        return maxi;
    }
};