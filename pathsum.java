import java.util.*;
class TreeNode
{
    int val;
    TreeNode left,right;
    TreeNode(int val)
    {
        this.val=val;
    }
}
public class Main
{
    public static boolean pathsum(TreeNode root,int target)
    {
        if(root==null)
        return false;
        if(root.left==null&&root.right==null)
        return target==root.val;
        
        return pathsum(root.left,target-root.val)||pathsum(root.right,target-root.val);
    }
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);
	TreeNode root=new TreeNode(in.nextInt());
	root.left=new TreeNode(in.nextInt());
	root.right=new TreeNode(in.nextInt());
	
	root.left.left=new TreeNode(in.nextInt());
	root.left.right=new TreeNode(in.nextInt());
	int target=in.nextInt();
	System.out.println(pathsum(root,target));
	}
}
