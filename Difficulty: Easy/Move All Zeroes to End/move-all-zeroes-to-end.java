class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int i=0,j=1;
        int n=arr.length;
        while(j<n){
            if(arr[i]==0){
            while(j<n && arr[j]==0 )
              j++;
              if(j<n)
               {
                   arr[i]=arr[j];
                   arr[j]=0;
                   
               }
               i++;
                  
            }
            else{
                i++;
                j++;
            }
        }
        
    }
}