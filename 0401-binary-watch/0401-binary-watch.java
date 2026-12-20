class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> list = new ArrayList<>();
        for(int i=0;i<12;i++){
            for(int j=0;j<60;j++){
                int totalBits = Integer.bitCount(i)+Integer.bitCount(j);
                if(totalBits == turnedOn){
                    String res = i + ":" + (j<10 ? "0" + j : j);
                    list.add(res);
                }
            }
        }
        return list;
    }
}