class Solution {
private:
    int solve(int index,vector<int> &nums,int currXor){
        if(index==nums.size()) return currXor;
        int pick=solve(index+1,nums,currXor^nums[index]);
        int notPick=solve(index+1,nums,currXor);
        return pick+notPick;
    }
public:
    int subsetXORSum(vector<int>& nums) {
        return solve(0,nums,0);
    }
};