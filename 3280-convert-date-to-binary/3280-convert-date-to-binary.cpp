class Solution {
public:
    string convertDateToBinary(string date) {
        int year=stoi(date.substr(0,4));
        int month=stoi(date.substr(5,2));
        int day=stoi(date.substr(8,2));
        string y=convBit(year);
        string m=convBit(month);
        string d=convBit(day);
        return y+"-"+m+"-"+d;
    }
private:
    string convBit(int num){
        string ans="";
        while(num!=0){
            int dig=num&1;
            char a=dig+'0';
            ans.push_back(a);
            num=num>>1;
        }
        reverse(ans.begin(),ans.end());
        return ans;
    }
};