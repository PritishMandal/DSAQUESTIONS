import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        // HashSet create kiya  jo unique elements store karega 
        HashSet<Integer> set = new HashSet<>();

        // Array ke har element ko traverse karenge
        for(int i = 0; i < nums.length; i++) {

            // Check karenge ki current element pehle se set mein hai ya nahi
            if(set.contains(nums[i])) {
                return true;  // Element already present hai matlab duplicate hai
            }

            // Agar element present nahi hai toh set mein add kar do
            set.add(nums[i]);
        }

        // Agar poora array check karne ke baad duplicate nahi mila
        return false;
    }
}