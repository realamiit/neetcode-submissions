class Solution {
    public boolean hasDuplicate(int[] n) {
//  Using HashMap 
    //   HashSet<Integer> set = new HashSet<>();
    //     for (int i = 0; i < n.length; i++) {
    //         if (set.contains(n[i])) {
    //             return true;
    //         }
    //         set.add(n[i]);


//   Using two pointer 
     Arrays.sort(n);   // tc = (n log n)
        for (int i = 1; i < n.length; i++) {
            if (n[i] == n[i - 1]) {
                return true;
            }
        }
   return false;
    }
}
// Time = O(n log n) 
// Space = O(1)