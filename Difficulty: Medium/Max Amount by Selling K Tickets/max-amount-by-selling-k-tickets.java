class Solution {
    public int maxAmount(int[] arr, int k) {
        // code here
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int x: arr)pq.add(x);
        int res=0;
        while(k>0 && !pq.isEmpty()){
            int x=pq.poll();
           res=res+x;
           res=res%1000000007;
           x--;
             if(x>0)
              pq.add(x);
              k--;
        }
        return res;
    }
}