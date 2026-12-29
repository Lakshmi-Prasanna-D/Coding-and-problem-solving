/*
class Node {
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/

class Solution {
    public boolean isHeap(Node root) {
        // code here
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        boolean flag=false;
      //  int x=root.data;
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                Node p=q.poll();
             
                if(p.left!=null){
                    if(flag)return false;
                    if(p.data>=p.left.data)
                      q.add(p.left);
                    else if(p.data < p.left.data) return false;
                    
                }
                else{
                    flag=true;
                }
                  
                if(p.right!=null){
                    if(flag)return false;
                    if(p.data>=p.right.data)
                     q.add(p.right);
                     else if ( p.data<p.right.data)return false;

                }else
                  {
                      flag=true;
                  }
               
               
            }
        }
        return true;
    }
}