class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int s=digitSum(x);
        if(x%s==0) return s;
        return -1;
    }
    static int digitSum(int n){
        int sum=0;
        while(n!=0){
            int dig=n%10;
            sum+=dig;
            n/=10;
        }
        return sum;
    }
}