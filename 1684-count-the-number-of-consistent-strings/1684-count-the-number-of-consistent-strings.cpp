class Solution {
private:
    bool consistentString(string host,string target){
        for(int i=0;i<host.length();i++){
            bool found=false;
            for(int j=0;j<target.length();j++){
                if(host[i]==target[j]){
                    found=true;
                    break;
                }
            }
            if(!found) return false;
        }
        return true;
    }
public:
    int countConsistentStrings(string allowed, vector<string>& words) {
        int count=0;
        for(int i=0;i<words.size();i++){
            if(consistentString(words[i],allowed)) count++;
        }
        return count;
    }
};