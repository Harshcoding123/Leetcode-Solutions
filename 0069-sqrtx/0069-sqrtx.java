class Solution {
    public int mySqrt(int x) {
        if(x==0||x==1) return x;
        long st= 1;
        long end =x/2;
        long ans=0;

        while(st<=end){
            long mid =(st+end)/2;
            if(mid*mid==x) return (int)mid;
            if(mid*mid>x) end =mid-1;
            else{
                ans =mid;
                 st = mid+1;
            }
        }
        return (int)ans;
        
    }
}