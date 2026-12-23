class Solution {
    public char nonRepeatingChar(String s) {
        // code here
        int a[]=new int[26];
        int n=s.length();
        Arrays.fill(a,-1);
        for(int i=0;i<n;i++){
          char ch=s.charAt(i);
          if(a[ch-'a']==-1)
             a[ch-'a']=i;
           else 
             a[ch-'a']=-2;
        }
        int res=Integer.MAX_VALUE;
        for(int i=0;i<26;i++){
            if(a[i]>-1)
                res=Math.min(res,a[i]);
        }
       if(res==Integer.MAX_VALUE) return '$';
       return s.charAt(res);
}
}
