class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {
        unordered_map<int,int> ump;
        for(int i=0;i<edges.size();i++){
            ump[edges[i][0]]++;
            ump[edges[i][1]]++;
        }
        for(auto x:ump) {
            if(x.second==edges.size()) return x.first;
        }
        return 0;
    }
};