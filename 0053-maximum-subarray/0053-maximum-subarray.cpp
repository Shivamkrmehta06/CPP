class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int currentSum=nums[0],maxSum=nums[0];
        for(int i=1;i<nums.size();i++){
            currentSum+=nums[i];
            if(currentSum<nums[i]){
                currentSum=nums[i];
            }
            if(currentSum>maxSum){
                maxSum=max(maxSum,currentSum);
            }
        }
        cout<<maxSum<<endl;
        return maxSum;
    }
};