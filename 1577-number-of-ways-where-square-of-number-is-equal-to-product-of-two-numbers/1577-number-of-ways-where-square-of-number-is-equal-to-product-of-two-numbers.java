class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        return count(nums1, nums2) + count(nums2, nums1);
    }

    public int count(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums2) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int ans = 0;

        for (int x : nums1) {

            long target = (long) x * x;

            for (int y : map.keySet()) {

                if (target % y != 0) continue;
// instead of doing y*z equal to target , we do z=target/y
                long z = target / y;

                if (z < y || z > Integer.MAX_VALUE) continue;
                // to avoid repetative calculation

                if (map.containsKey((int) z)) {
//two conditions 1.) if both no.'s are same 
               //2.) if both no.'s are diff.
                    if (y == z) {
                        int freq = map.get(y);
                        ans += freq * (freq - 1) / 2;
                    } 
                    else {
                        ans += map.get(y) * map.get((int) z);
                    }
                }
            }
        }

        return ans;
    }
}