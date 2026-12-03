class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        //core idea: if two prefix sum remainder are equal means they both multiple of k , and the elements between them is greater then 2 . then it is a good subarray


        HashMap<Integer , Integer> map = new HashMap<>();
        map.put(0,-1);
        int sum =0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int rem = sum%k;
            if(map.containsKey(rem)){
                if(i-map.get(rem) >= 2) return true;
            }else{
                map.put(rem , i);
            }
        }
        return false;
        
    }
}



