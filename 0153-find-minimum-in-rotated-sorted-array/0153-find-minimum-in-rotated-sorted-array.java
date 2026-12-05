class Solution {
    public int findMin(int[] nums) {
        int beg = 0, end = nums.length - 1, mid;

        while (beg <= end) {
            if (nums[beg] <= nums[end]) return nums[beg];

            mid = (beg + end) / 2;

            if (nums[beg] <= nums[mid]) beg = mid + 1;
            else end = mid;
        }
        return -1;
    }
}