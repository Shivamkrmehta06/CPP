// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) {
        int bad=-1;
        while(n>=0){
            if(!isBadVersion(n)){
                break;
            }
            bad=n;
            n--;
        }
        return bad;
    }
};