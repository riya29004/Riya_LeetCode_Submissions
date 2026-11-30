class Solution {
     public int[] searchRange(int[] nums, int target) {
        int[] arr = {-1 , -1};
        int fo = firstoccurance(nums , target);
        int lo = lastoccurance(nums , target);
        arr[0] = fo;
        arr[1] = lo;
        return arr;
    }

    public int firstoccurance(int[] nums , int target){
        int s=0;
        int e = nums.length-1;
        int ans = -1;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                ans=mid;
                e= mid-1;
           }else if(nums[mid] < target){
            s = mid+1;
           }else{
            e = mid-1;
           }
        }
        return ans;
    }
    public int lastoccurance(int[] nums , int target){
        int s=0;
        int e = nums.length-1;
        int ans = -1;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                ans=mid;
                s= mid+1;
           }else if(nums[mid] < target){
            s = mid+1;
           }else{
            e = mid-1;
           }
        }
        return ans;
    }
   
}