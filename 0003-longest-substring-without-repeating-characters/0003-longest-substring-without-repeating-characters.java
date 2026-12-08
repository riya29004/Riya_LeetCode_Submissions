class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashMap<Character , Integer> map = new HashMap<>();
       int l=0;
       int r =0;
       int n = s.length();
       int res=0;
       while(l<n && r<n){
        char ch = s.charAt(r);
        map.put(ch , map.getOrDefault(ch , 0)+1);
        while(map.get(ch) > 1){
            if(map.get(s.charAt(l)) == 0) map.remove(s.charAt(l));
            else map.put(s.charAt(l) , map.get(s.charAt(l))-1);
            l++;
        }
        res = Math.max(res , (r-l+1));
        r++;
       }
       return res;
    }
}

           