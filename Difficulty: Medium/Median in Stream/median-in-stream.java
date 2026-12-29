class Solution {
    public ArrayList<Double> getMedian(int[] arr) {
        // code here
        int n=arr.length;
        ArrayList<Double> res=new ArrayList<>();
        PriorityQueue<Integer> max=new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> min=new PriorityQueue<>();
        
        for(int i=0;i<n;i++){
            int x=arr[i];
           if(max.isEmpty() || x<=max.peek()){
               max.add(arr[i]);
           }
           else
            min.add(arr[i]);
            if (max.size() > min.size() + 1) {
                min.add(max.poll());
            }
            else if (min.size() > max.size()) {
                max.add(min.poll());
            }
        
           double median;

           if (max.size() > min.size()) {
               median = max.peek();
           } else {
               median = (max.peek() + min.peek()) / 2.0;
           }

          
            res.add(median);
        }
        return res;
    }
}