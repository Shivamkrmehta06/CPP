class Solution {
public:
    int minBitFlips(int start, int goal) {
        int count=0;
        while(start!=goal){
            int startBit=start&1;
            int goalBit=goal&1;
            if((startBit^goalBit)==1){
                count++;
            }
            start=start>>1;
            goal=goal>>1;
        }
        return count;
    }
};