class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n<2) return 0;
        Arrays.sort(nums);
        int result=Integer.MIN_VALUE;
        for(int i=1;i<n;i++) result=Math.max(result,nums[i]-nums[i-1]);
        return result;
    }
}