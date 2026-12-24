class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n=nums1.length,m=nums2.length;
        int[] result=new int[Math.max(m,n)];
        Set<Integer> hs1=new HashSet<>(),hs2=new HashSet<>();
        for(int i:nums1) hs1.add(i);
        for(int i:nums2) hs2.add(i);
        int r=0;
        if(hs1.size()>hs2.size()){
            for(int k: hs1){
                if(hs2.contains(k)) result[r++]=k;
            }
        }else{
            for(int k: hs2){
                if(hs1.contains(k)) result[r++]=k;
            }
        }
        return Arrays.copyOf(result, r);
    }
}