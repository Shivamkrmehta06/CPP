class Solution {
private:
    int maxi(vector<int> nums){
        int max=INT_MIN;
        for(auto x:nums){
            if(x>max) max=x;
        }
        return max;
    }
    int mini(vector<int> nums){
        int min=INT_MAX;
        for(auto x:nums){
            if(x<min) min=x;
        }
        return min;
    }
public:
    double minimumAverage(vector<int>& nums) {
        double minx=DBL_MAX;
        while(!nums.empty()){
            double maxe=maxi(nums);
            double mine=mini(nums);
            double avg=(maxe+mine)/2.0;
            minx=min(avg,minx);
            auto it = find(nums.begin(), nums.end(),maxe);
            if (it != nums.end()) {
                nums.erase(it);
            }
            auto it2=find(nums.begin(),nums.end(),mine);
            if(it2!=nums.end()) nums.erase(it2);
        }
        return minx;
    }
};