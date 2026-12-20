class Solution {
    public ArrayList<Integer> pattern(int n) {
        // code here
        
        ArrayList<Integer> res=new ArrayList<>();
        
        res.add(n);
        if(n<=0)return res;
        int t=n;
        sub(t,n-5,res);
        n=res.getLast();
        add(t,n,res);
        return res;
    }
  void sub(int t,int n , ArrayList<Integer> res){
      if(n<=0){
          res.add(n);
          return;}
       res.add(n);
       sub(t,n-5,res);
  }void add(int t , int n , ArrayList<Integer> res){
      if(n==t)return;
      res.add(n+5);
      add(t,n+5,res);
  }
        
    
    
}