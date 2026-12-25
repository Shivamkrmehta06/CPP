class Solution {
public:
    int minMoves(vector<int>& nums) {
        auto it=max_element(nums.begin(),nums.end());
        vector<int> ans;
        for(int i=0;i<nums.size();i++){
            if(nums[i]==(*it)) continue;
            else{
                int dig=(*it)-nums[i];
                ans.push_back(dig);
            }
        }
        for(auto x:ans) cout<<x<<endl;
        return accumulate(ans.begin(),ans.end(),0);
    }
};