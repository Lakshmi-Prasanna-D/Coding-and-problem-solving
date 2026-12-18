/* Structure of Binary Tree Node
class Node
{
    int data;
    Node left, right;
    Node(int item)
    {
        data = item;
        left = right = null;
    }
}*/

class Solution {
    void mirror(Node root) {
        // code here
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                Node p=q.poll();
                Node left=p.left;
                Node right=p.right;
               p.left=right;
              p.right=left;
              if(left!=null)q.add(left);
              if(right!=null)q.add(right);
            }
        }
    }
}