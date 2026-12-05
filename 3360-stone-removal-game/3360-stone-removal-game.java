class Solution {
    static boolean winning(int n,boolean wins,int torem){
        if(n<torem) return !wins;
        return winning(n-torem,!wins,torem-1);
    }
    public boolean canAliceWin(int n) {
        boolean wins=true;
        return winning(n,wins,10);
    }
}