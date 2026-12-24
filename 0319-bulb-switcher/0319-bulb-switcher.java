class Solution {
    public int bulbSwitch(int n) {
        int result=0;
        while(result*result<=n) result++;
        return result-1;
    }
}