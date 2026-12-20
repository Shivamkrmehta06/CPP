class Solution {
    public int findClosest(int x, int y, int z) {
        int pes1=Math.abs(z-x);
        int pes2=Math.abs(z-y);
        if(pes1==pes2) return 0;
        if(pes1>pes2) return 2;
        return 1;
    }
}