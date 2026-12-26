class Solution {
    static ArrayList<Integer> kthLargest(int[] arr, int k) {
        // code here
        int n=arr.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        ArrayList<Integer> res=new ArrayList<>();
       
        for(int i=0;i<n;i++){
            pq.add(arr[i]);
          while(pq.size()>k)
            pq.poll();
            if(pq.size()==k){
                res.add(pq.peek());
                
            }
            else
              res.add(-1);
        }
        return res;
        
    }
}