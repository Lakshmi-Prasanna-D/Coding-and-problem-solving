class Solution {
    public int findCenter(int[][] edges) {
   int n=edges.length;
        HashSet<Integer> hs=new HashSet<>();
        int[] freq=new int[n+2];
        
      for (int[] edge : edges) {
            freq[edge[0]]++;
            freq[edge[1]]++;
        }

       
       for(int i=1;i<=n+1 ; i++){
          if(freq[i]==n)return i;
       }
       return -1;
          
    }
}