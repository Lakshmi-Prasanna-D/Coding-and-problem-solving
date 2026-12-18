/*
Definition for Node
class Node
{
    int data;
    Node left;
    Node right;

    Node(int data)
    {
        this.data = data;
        left = null;
        right = null;
    }
}
*/
class Solution {
    public int getSize(Node root) {
        // code here
        if(root==null)return 0;
        int res=0;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int n=q.size();
            res+=n;
            for(int i=0;i<n;i++){
                Node t=q.poll();
                if(t.left!=null)
                    q.add(t.left);
                if(t.right!=null)
                   q.add(t.right);
            }
        }
        return res;
    }
}