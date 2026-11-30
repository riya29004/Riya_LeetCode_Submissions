class Solution {
    public int searchInsert(int[] nums, int target) {
        // KEY POINT: If the target is not present, we return low because, when Binary Search terminates, low points to the smallest index at which the target can be inserted while maintaining the sorted order

        int low =0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) low = mid+1;
            else high = mid-1;
        }
        return low;
    }
}