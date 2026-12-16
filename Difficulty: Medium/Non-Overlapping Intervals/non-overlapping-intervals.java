class Solution {
    public int minRemoval(int intervals[][]) {
        // code here
        int n=intervals.length;
        Arrays.sort(intervals , (a,b)-> a[1]-b[1]);
        int c=0;
        int start=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<start)
              c++;
            else
              start=intervals[i][1];
        }
        return c;
            }
}
