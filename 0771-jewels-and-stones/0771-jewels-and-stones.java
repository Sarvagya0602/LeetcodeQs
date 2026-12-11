class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int result=0;
        Set<Character> hs=new HashSet<>();
        for(int i=0;i<jewels.length();i++) hs.add(jewels.charAt(i));
        for(int i=0;i<stones.length();i++){
            if(hs.contains(stones.charAt(i))) result++;
        }
        return result;
    }
}