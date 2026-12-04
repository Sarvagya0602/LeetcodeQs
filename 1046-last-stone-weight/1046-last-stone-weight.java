class Solution {
     static int qcheck(PriorityQueue<Integer> pq){
        if(pq.size()==0) return 0;
        if(pq.size()==1) return (int)pq.peek();

        int a=(int)pq.poll();
        int b=(int)pq.poll();
        if(b!=a) pq.add(a-b);
        
        return qcheck(pq);
    }
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:stones){
            pq.add(i);
        }

        return qcheck(pq);
    }
}