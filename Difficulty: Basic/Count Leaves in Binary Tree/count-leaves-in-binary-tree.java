/* Binary Tree node Structure 
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}*/

class Solution {
    int countLeaves(Node node) {
        // code here 
        int c=0;
        Queue<Node> q=new LinkedList<>();
       q.add(node);
       while(!q.isEmpty()){
          int n=q.size();
          for(int i=0;i<n;i++){
              Node x=q.poll();
             if(x.left==null && x.right==null)
              {
                  c++;
                  continue;
              }
              if(x.left!=null)
                  q.add(x.left);
            if(x.right!=null)
               q.add(x.right);
               
                 
          }
       }
       return c;
    }
}