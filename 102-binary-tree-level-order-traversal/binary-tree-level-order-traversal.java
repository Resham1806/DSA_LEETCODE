class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> al=new ArrayList<>();
        dfs(root,0,al);
        return al;
 
    }

    public void dfs(TreeNode root, int l, List<List<Integer>> al){
        if(root==null){
            return;
        }

        if(al.size()==l){
            List<Integer> li=new ArrayList<>();
            li.add(root.val);
            al.add(li);
        }
        else{
            al.get(l).add(root.val);
        }

        dfs(root.left, l+1, al);
        dfs(root.right, l+1, al);

    }
}
