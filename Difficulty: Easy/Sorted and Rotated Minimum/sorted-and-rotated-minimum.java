class Solution {
    public int findMin(int[] arr) {
        // code here
        int min=Integer.MAX_VALUE;
        for(int x:arr)
          min=Math.min(x,min);
        return min;
    }
}
