class Solution {
    public long subarrayXor(int arr[], int k) {
        // code here
        int n=arr.length;
       HashMap<Integer,Integer> hm=new HashMap<>();
              int xor=0;
              int c=0;
              for(int x:arr){
                 xor^=x;
              if(xor==k)c++;
                  if(hm.containsKey(xor^k))
                    c+=hm.get(xor^k);
               hm.put(xor,hm.getOrDefault(xor,0)+1);
              }
              return c;
    }
}