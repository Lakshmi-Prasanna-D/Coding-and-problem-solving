class Solution {
    public ArrayList<Integer> sieve(int n) {
        // code here
        boolean primes[]=new boolean [n+1];
        Arrays.fill(primes,true);
      primes[0]=false;
      primes[1]=false;
      
      for(int i=2;i<=n;i++){
          if(primes[i])
          {
              for(int j = i * i; j <= n; j += i) {
                                  primes[j] = false;
                              }
          }
      }
      ArrayList<Integer> res=new ArrayList<>();
      for(int i=2;i<=n;i++){
          if(primes[i])
            res.add(i);
      }
      return res;
    }
}