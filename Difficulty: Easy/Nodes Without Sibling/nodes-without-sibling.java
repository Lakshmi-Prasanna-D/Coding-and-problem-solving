/* Definition of Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};
*/

class Solution {
    public List<Integer> noSibling(Node root) {
        // code here
        List<Integer> res=new ArrayList<>();
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
          
            int n=q.size();
            for(int i=0;i<n;i++){
                Node p=q.poll();
                if(p.left==null && p.right!=null){
                    res.add(p.right.data);
                    q.add(p.right);
                }
                else if(p.right==null && p.left!=null){
                    res.add(p.left.data);
                    q.add(p.left);
                }else if(p.left!=null && p.right!=null){
                    q.add(p.left);
                    q.add(p.right);
                }
            }
        }
        if(res.size()==0)res.add(-1);
      res.sort(Comparator.naturalOrder());
      return res;
    }
}