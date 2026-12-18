/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
    public int height(Node root) {
        // code here
        if(root==null)return 0;
        int left=findheight(root.left);
        int right=findheight(root.right);
       return Math.max(right,left);
    }
  
    int findheight(Node root){
         if(root==null)return 0;
         int left=0,right=0;
       
         left=1+findheight(root.left);
      
         right=1+findheight(root.right);
          return Math.max(left,right);
    }
}