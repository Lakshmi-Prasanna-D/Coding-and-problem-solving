class Solution {
  public int exactlyK(int arr[], int k) {
    // code here
    return atmost(arr, k) - atmost(arr, k - 1);
  }
  int atmost(int arr[], int k) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    int n = arr.length;
    int l = 0, r = 0;
    int res = 0;
    while (r < n) {

      hm.put(arr[r], hm.getOrDefault(arr[r], 0) + 1);
      while (hm.size() > k) {
        hm.put(arr[l], hm.get(arr[l]) - 1);
        if (hm.get(arr[l]) <= 0)
          hm.remove(arr[l]);
        l++;
      }
      if (hm.size() <= k)
        res+=(r-l+1);
      r++;
    }
    return res;
  }
}
