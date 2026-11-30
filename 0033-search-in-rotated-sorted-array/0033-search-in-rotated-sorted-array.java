class Solution {
    public int search(int[] nums, int target) {
        int start=0;
        int n=nums.length-1;
        int end = n;
        int mid=-1;
        // if(n%2==0){
        //     mid = start+(end-start)/2;
        // }else{
        //     mid = (start+end)/2;
        // }
        while(start<=end){
            mid = start+(end-start)/2;
            if(nums[mid] == target){
                return mid;
            }
            if(nums[start] <= nums[mid]) { // left sorted
             if(target >= nums[start] && target < nums[mid])
                end = mid - 1;
             else
             start = mid + 1;
            } else { // right sorted
           if(target > nums[mid] && target <= nums[end])
            start = mid + 1;
           else
           end = mid - 1;
            }

        }

        return -1;
    }
}