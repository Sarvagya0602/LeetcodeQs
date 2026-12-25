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
    static List<Integer> l1=new ArrayList<>(),l2=new ArrayList<>();
    static void inorder(TreeNode root,int lno){
        if(root==null) return;

        inorder(root.left,lno);
        if(lno==0) l1.add(root.val);
        else l2.add(root.val);
        inorder(root.right,lno);
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        l1.clear();
        l2.clear();
        List<Integer> result=new ArrayList<>();
        inorder(root1,0);
        inorder(root2,1);
        int i=0,j=0,m=l1.size(),n=l2.size();
        while(i<m && j<n){
            if(l1.get(i)<l2.get(j)) result.add(l1.get(i++));
            else result.add(l2.get(j++));
        }

        while(i<m)  result.add(l1.get(i++));
        while(j<n)  result.add(l2.get(j++));
        
        return result;
        
    }
}