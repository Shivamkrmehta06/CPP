class Solution {
public:
    vector<int> nextGreaterElement(vector<int>& nums1, vector<int>& nums2) {
        vector<int> ans;
        unordered_map<int,int> ump;
        for(int i=0;i<nums2.size();i++) ump[nums2[i]]=i;
        for(int i=0;i<nums1.size();i++){
            int index=ump[nums1[i]];
            int gE=-1;
            for(int j=index;j<nums2.size();j++){
                if(nums2[j]>nums1[i]){
                    gE=nums2[j];
                    break;
                }
            }
            ans.push_back(gE);
        }
        return ans;
    }
};