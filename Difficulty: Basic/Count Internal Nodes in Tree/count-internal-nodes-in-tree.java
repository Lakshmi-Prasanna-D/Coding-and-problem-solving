/* Binary Tree Node Structure
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}*/

class Solution {
    public int countNonLeafNodes(Node root) {
        // code here
        Queue<Node> q=new LinkedList<>();
        q.add(root);
       // int n=0;
        int c=0;
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                Node t=q.poll();
                if(t.left!=null || t.right!=null){
                    c++;
                }
                if(t.left!=null)
                   q.add(t.left);
                   if(t.right!=null)
q.add(t.right);}
                   
                
            }
            return c;
        }
    
}