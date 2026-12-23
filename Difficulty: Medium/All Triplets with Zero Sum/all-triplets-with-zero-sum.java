class Solution {
    public List<List<Integer>> findTriplets(int[] arr) {
        // Your code here
        int n=arr.length;
  int a[][]=new int[n][2];
  
    for(int i=0;i<n;i++){
        a[i][0]=arr[i];
        a[i][1]=i;
    }
        Arrays.sort(a,(x,y)->x[0]-y[0]);
    List<List<Integer>> res =new ArrayList<>();
        for(int i=0;i<n;i++){
            
            int l=i+1;
            int r=n-1;
            while(l<r){
                int sum=a[i][0]+a[l][0]+a[r][0];
                if(sum==0){
                    List<Integer> al=new ArrayList<>();
                    al.add(a[i][1]);
                    al.add(a[l][1]);
                    al.add(a[r][1]);
                    Collections.sort(al);
                    res.add(al);
                    l++;r--;
                }
                else if(sum<0)
                     l++;
                else r--;
            }
        }
        return res;
    }
}