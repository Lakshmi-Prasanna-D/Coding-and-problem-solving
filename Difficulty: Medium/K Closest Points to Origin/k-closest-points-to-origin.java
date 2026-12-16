class Solution {
    public ArrayList<ArrayList<Integer>> kClosest(int[][] points, int k) {
        // code here
       
     ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        int n=points.length;
       int a[][]=new int[n][2];
        for(int i=0;i<n;i++){
            int x= points[i][0]*points[i][0];
            int y=points[i][1]*points[i][1];
            int d=x+y;
            a[i][0]=d;
            a[i][1]=i;
        }
        Arrays.sort(a,(x,y)->x[0]-y[0]);
        for(int i=0;i<k;i++){
            int ind=a[i][1];
            ArrayList<Integer> al=new ArrayList<>();
           int x=points[ind][0];
           int y=points[ind][1];
           al.add(x);
           al.add(y);
           res.add(al);
        }
        return res;
        
        
    }
}