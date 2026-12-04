class Solution {
    public int lengthOfLongestSubstring(String s) {
        int result=0;
        int l=0,r=0;
        Set<Character> h=new HashSet<>();
        while(r<s.length()){
            if(h.contains(s.charAt(r))){
                h.remove(s.charAt(l));
                l++;
            } else{
                h.add(s.charAt(r));
                result=Math.max(result,r-l+1);
                r++;
            }
        }
        return result;
    }
}