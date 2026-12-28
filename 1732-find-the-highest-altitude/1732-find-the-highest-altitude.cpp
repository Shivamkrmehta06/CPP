class Solution {
public:
    int largestAltitude(vector<int>& gain) {
        int maxAltitude=0;
        accumulate(gain.begin(),gain.end(),0,[&](int current,int g){
            current+=g;
            maxAltitude=max(maxAltitude,current);
            return current;
        });
        return maxAltitude;
    }
};