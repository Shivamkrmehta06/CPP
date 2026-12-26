class Solution {
public:
    vector<int> sortedSquares(vector<int>& nums) {
        for(int i=0;i<nums.size();i++){
            int prod=nums[i]*nums[i];
            nums[i]=prod;
        }
        cout<<"Before Sorting"<<endl;
        for(auto x:nums) cout<<x<<" ";
        cout<<endl<<"After Sorting"<<endl;
        sort(nums.begin(),nums.end());
        for(auto x:nums) cout<<x<<" ";
        return nums;
    }
};