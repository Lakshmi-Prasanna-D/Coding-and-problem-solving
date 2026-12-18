/* Definition for Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int val) {
        data = val;
        left = null;
        right = null;
    }
} */

class Solution {
    static int sumBT(Node root) {
        // code here
        if(root==null)return 0;
                int res=0;
                Queue<Node> q=new LinkedList<>();
                q.add(root);
                while(!q.isEmpty()){
                    int n=q.size();
                   
                    for(int i=0;i<n;i++){
                        Node t=q.poll();
                        res+=t.data;
                        if(t.left!=null)
                            q.add(t.left);
                        if(t.right!=null)
                           q.add(t.right);
                    }
                }
                return res;
    }
}