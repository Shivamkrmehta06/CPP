class Solution {
public:
    int diagonalSum(vector<vector<int>>& mat) {
        int ps=0,ds=0;
        for(int i=0;i<mat.size();i++){
            ps+=mat[i][i];
        }
        int n=mat.size()-1;
        for(int i=0;i<mat.size();i++){
            if(i==n) {
                n--;
                continue;
            }
            ds+=mat[i][n];
            n--;
        }
        return ps+ds;
    }
};