class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int res=0;
        int n=arr.length;
        int c0=0,c1=0;
for(int i=0 ; i<n;i++){
    if(arr[i]==0){
        c0++;
        if(c1>0){
        res=Math.max(res,c1);
        c1=0;}
    }
    else{
        c1++;
        if(c0>0){
        res=Math.max(res,c0);
            c0=0;
        }
    }
        
    }

res=Math.max(res,Math.max(c0,c1));
return res;
}
}
