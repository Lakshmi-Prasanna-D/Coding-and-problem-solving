class Solution {
    public int kthMissing(int[] arr, int k) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        for(int x:arr)hs.add(x);
        int x=1;
        int c=0;
        int res=1;
          while(c<k){
              if(!hs.contains(x)){
                 c++;
                 res=x;
                 }
               x++; 
                 
          }
          return res;
    }
}