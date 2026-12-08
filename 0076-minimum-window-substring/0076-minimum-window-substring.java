class Solution {
    public String minWindow(String s, String t) {
       int[] required = new int[128];
       int[] window = new int[128];
       int m = s.length();
       int n = t.length();
       int i=0;
       int j=0;
       int result = Integer.MAX_VALUE;

       for(char ch : t.toCharArray()){
        required[ch]++;
       }

       int requiredcount=0;

       for(int count : required){
        if(count > 0) requiredcount++;
       }

       int start =0;
       int formed =0;
       while(j<s.length()){

        char ch = s.charAt(j);
        window[ch]++;

        if(required[ch] > 0 && required[ch] == window[ch]) formed++;
        while(formed == requiredcount){
           if (j - i + 1 < result) {
                    result = j - i + 1;
                    start = i;
            }
        char left = s.charAt(i);
        window[left]--;

        if(required[left] > 0 &&
                    window[left] < required[left]) {
                    formed--;
        }

        i++;
       }
       j++;
}
return result == Integer.MAX_VALUE ? "" : s.substring(start , start+result); 
}

}
