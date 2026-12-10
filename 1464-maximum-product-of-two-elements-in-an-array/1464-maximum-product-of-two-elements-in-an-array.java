class Solution {
    public int maxProduct(int[] nums) {
        Queue<Integer> maxheap=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:nums) maxheap.add(i);
        int result=maxheap.poll()-1;
        return result*(maxheap.poll()-1);
    }
}