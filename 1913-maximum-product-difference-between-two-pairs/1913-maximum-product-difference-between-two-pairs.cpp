class Solution {
public:
    int maxProductDifference(vector<int>& nums) {
        sort(nums.begin(),nums.end());
        for(auto x:nums) cout<<x<<" ";
        int first=nums[nums.size()-1]*nums[nums.size()-2];
        int second=nums[0]*nums[1];
        return first-second;
    }
};