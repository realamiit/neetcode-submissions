class Solution {
    public boolean hasDuplicate(int[] nums) {

    //   HashSet<Integer> set = new HashSet<>();
    //     for (int i = 0; i < nums.length; i++) {
    //         if (set.contains(nums[i])) {
    //             return true;
    //         }
    //         set.add(nums[i]);

     Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
   return false;
    }
}

// Time = O(n log n) 
// Space = O(1)