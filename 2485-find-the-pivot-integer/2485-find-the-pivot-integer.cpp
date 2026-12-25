class Solution {
public:
    int pivotInteger(int n) {
        int sum=0;
        for(int i=1;i<=n;i++) sum+=i;
        int revsum=0;
        int ans=0;
        for(int i=n;i>=1;i--){
            revsum+=i;
            if(sum==revsum) ans=i;
            sum-=i;
        }
        return (ans==0)?-1:ans;
    }
};