 public class Solution{  
    public static class TreeNode{
        int val;
        TreeNode left,right;
        TreeNode(){}
        public TreeNode (int x){
            this.val=x;
            left=right=null;
        }

    }
    public static TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {
        if(root==null || root.val==p || root.val ==q) return root;

        TreeNode left = lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);

        if(left!=null && right!=null ) return root;

        return  left==null ? right : left;
    }
    // public static TreeNode buildTree(int []arr){
    //     if(arr.length==0) return new TreeNode();
    //     Queue<TreeNode> queue= new LinkedList<>();
    //     TreeNode root = new TreeNode(arr[0]);
    //     queue.offer(root);
    //     int i=0;
    //     while(!queue.isEmpty() && i<arr.length)
    //     {
    //         TreeNode curr = queue.poll();
    //         if(i<arr.length && i!=-1){
    //             curr.left= new TreeNode(arr[i]);
    //             queue.add(curr.left);
    //         }
    //         i++;
    //         if(i<arr.length && i!=-1){
    //             curr.right= new TreeNode(arr[i]);
    //             queue.add(curr.right);}
    //             i++;
    //     }
    //     return root;
    // }
    // public static void main(String []args)
    // {
    //     int []arr= {3,5,1,6,2,0,8,-1,-1,7,4};
    //     TreeNode root = buildTree(arr);
    //     TreeNode lca= lowestCommonAncestor(root,5,1);
    //     System.out.println(lca.val);
    // }
}


