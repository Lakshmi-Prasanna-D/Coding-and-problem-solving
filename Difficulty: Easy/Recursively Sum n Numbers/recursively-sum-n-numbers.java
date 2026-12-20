class Solution {
    public int recursiveSum(int n) {
        // code here
        int sum=0;
      sum=  f(sum,n);
        return sum;
    }
    int  f(int sum,int n){
        if(n==0)return sum;
        sum+=n;
         return f(sum,n-1);
    }
    
}