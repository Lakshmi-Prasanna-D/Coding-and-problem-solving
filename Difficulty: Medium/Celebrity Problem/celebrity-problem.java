class Solution {
    public int celebrity(int mat[][]) {
        // code here
        int n=mat.length;
        int knows[]=new int[n];
        int knownBy[]=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j && mat[i][j]==1){
                    knows[i]++;
                    knownBy[j]++;
                }
            }
        }
            for(int i=0;i<n;i++){
                if(knows[i]==0 && knownBy[i]==n-1)
                   return i;
            }
        
        return -1;
        
    }
    
}