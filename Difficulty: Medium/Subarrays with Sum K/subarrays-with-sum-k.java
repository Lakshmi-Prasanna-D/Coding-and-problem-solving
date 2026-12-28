class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // code here
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0;
        int c=0;
        for(int x:arr){
            sum+=x;
        if(sum==k)c++;
            if(hm.containsKey(sum-k))
              c+=hm.get(sum-k);
         hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return c;
    }
}