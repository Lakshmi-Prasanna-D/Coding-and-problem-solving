/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node mergeKLists(Node[] arr) {
        // code here
      int n=arr.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            Node node=arr[i];
            while(node!=null){
              pq.add(node.data);
                node=node.next;
            }
        }
    Node dummy=new Node(-1);
    Node p=dummy;
    while(!pq.isEmpty()){
        int x=pq.poll();
        Node t =new Node(x);
        p.next=t;
        p=p.next;
        
    }
    return dummy.next;
        
    }
}