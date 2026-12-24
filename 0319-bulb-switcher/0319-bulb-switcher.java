class Solution {
    public int bulbSwitch(int n) {
        if(n==0)return 0;
        if(n<=3)return 1;
        int c=1;
      
       for(int i=2;i*i<=n;i++){
        c++;
       
       }
       return c;
    }
}