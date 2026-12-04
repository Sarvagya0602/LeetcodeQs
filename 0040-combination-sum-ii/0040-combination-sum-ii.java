
class Solution {
    static void bact(int[] candidates, int target, List<List<Integer>> result, List<Integer> subresult, int n, int beg) {
        if(target == 0) {
            result.add(new ArrayList<>(subresult));
            return;
        }
        for(int i = beg; i < n; i++) {
            if(i > beg && candidates[i] == candidates[i-1])
                continue;
            if(candidates[i] > target)
                break;
            subresult.add(candidates[i]);
            bact(candidates, target - candidates[i],result, subresult, n, i + 1);
            subresult.remove(subresult.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        int n = candidates.length;
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subresult = new ArrayList<>();

        bact(candidates, target, result, subresult, n, 0);

        return result;
    }
}
