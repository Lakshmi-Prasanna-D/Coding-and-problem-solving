class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        // code here
        int n=q.size();
        if(n<k)return q;
        int a[]=new int[n];
        int i=0;
        while(!q.isEmpty())
           {
               a[i]=q.poll();
               i++;
           }
        i=0;
      
      k--;
    
        while(i<k){
            int t=a[i];
            a[i]=a[k];
            a[k]=t;
            i++;
            k--;
        }
    for(int x:a)
       q.add(x);
       return q;
    }
}