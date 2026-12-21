class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int sum=0;
        for(int i=0;i<jewels.length();i++){
            sum+=count(stones,jewels.charAt(i));
        }
        return sum;
    }
    static int count(String stones,char jewels){
        int count=0;
        for(int i=0;i<stones.length();i++){
            if(stones.charAt(i)==jewels) count++;
        }
        return count;
    }
}