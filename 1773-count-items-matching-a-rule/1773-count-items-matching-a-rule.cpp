class Solution {
public:
    int countMatches(vector<vector<string>>& items, string ruleKey, string ruleValue) {
        int n=0;
        if(ruleKey=="color") n=1;
        if(ruleKey=="name") n=2;
        int count=0;
        for(int i=0;i<items.size();i++){
            if(items[i][n]==ruleValue) count++;
        }
        cout<<count<<endl;
        return count;
    }
};