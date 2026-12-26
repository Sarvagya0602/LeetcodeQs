class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        Set<Integer> hs=new HashSet<>();
        for(int i:bulbs){
            if(hs.contains(i)) hs.remove(i);
            else hs.add(i);
        }
        List<Integer> result=new ArrayList<>();
        for(int i:hs) result.add(i);
        Collections.sort(result);
        return result;
    }
}