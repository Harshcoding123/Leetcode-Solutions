class Solution {
    boolean func(int w[],int val,int d){
       int idx=0;
        while(d>0){
             int sum=0;
        while(idx<w.length&&sum+w[idx]<=val){
            sum+=w[idx];
            idx++;
        }
        d--;
        }
        if(idx<w.length) return false;
        return true;

    }
    public int shipWithinDays(int[] w, int d) {
        int ans=0;
        int sum=0;
        for(int i=0;i<w.length;i++){
            sum+=w[i];
        }
        int st =1;int end= sum;
        while(st<=end){
            int mid =st+(end-st)/2;
            if(func(w,mid,d)) {
                ans =mid;
                end =mid-1;
            }else{
                st=mid+1;
            }
        }
        return ans;
    }
}