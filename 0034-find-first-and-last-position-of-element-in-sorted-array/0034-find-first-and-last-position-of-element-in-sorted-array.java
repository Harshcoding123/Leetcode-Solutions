class Solution {
    public int[] searchRange(int[] nums, int t) {
        int []a= new int[2];
        a[0] =-1;a[1]= -1;
        int st= 0;int end= nums.length-1;
        while(st<=end){
            int mid =(st+end)/2;
            if(nums[mid]==t) {
                a[0]= mid;
                end= mid-1;
            }else if(nums[mid]<t) st= mid+1;
            else end =mid-1;
        }

         st= 0; end= nums.length-1;
        while(st<=end){
            int mid =(st+end)/2;
            if(nums[mid]==t) {
                a[1]= mid;
                st =mid+1;         
            }else if(nums[mid]<t) st= mid+1;
            else end =mid-1;
        }

        return a;
        
    }
}