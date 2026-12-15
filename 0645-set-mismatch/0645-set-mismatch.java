class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        int n=nums.length;
        int miss=1;
        int duplicate=1;
        for(int x:nums){
            if(!hs.contains(x))
              hs.add(x);
            else
              duplicate=x;
           }
           int start=1;
           while(start<=n){
            if(!hs.contains(start)){
               miss=start;
               break;
            }
            start++;
           }
           return new int[]{duplicate,miss};
    }
}