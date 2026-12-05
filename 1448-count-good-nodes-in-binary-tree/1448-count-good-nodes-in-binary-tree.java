/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static int result;
    static void dfs(TreeNode root,List<Integer> path){
        if(root==null) return;
        boolean isgood=true;
        for(Integer i:path){
            if(i>root.val) {
                isgood=false;
                break;
            }
        }
        if(isgood) result++;

        path.add(root.val);
        dfs(root.left,path);
        dfs(root.right,path);
        path.remove(path.size()-1);
    }

    public int goodNodes(TreeNode root) {
        result=0;
        List<Integer> path=new ArrayList<>();
        dfs(root,path);
        return result;
        
    }
}