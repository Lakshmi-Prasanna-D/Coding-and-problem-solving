import java.util.stream.Stream;
class Solution {
    public int josephus(int n, int k) {
        // code here
       int res = 0; // J(1, k)

               for (int i = 2; i <= n; i++) {
                   res = (res + k) % i;
               }

               return res + 1; // convert to 1-based
       
    }
    
   
}