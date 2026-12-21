class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start=1,end=0;
        for(int i:piles) 
            end=Math.max(end,i);  
        int result=end;
        while(start<=end){
            int mid=(start+end)/2;
            long sum=0;
            for(int i:piles) sum+=(i+mid-1)/mid;
            if (sum <= h) {
                result = mid;
                end = mid-1;
            } else start=mid+1;
        }
        return result;
    }
}