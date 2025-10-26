// LeetCode 219

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class problem_three extends Solution {

    static boolean containsDuplicateTwo(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            
            if (map.containsKey(nums[i])) { // i=2
                int prevIndex = map.get(nums[i]); // prevIndex=0
                if (Math.abs(i - prevIndex) <= k) { //
                    return true;
                } else {
                    map.put(nums[i], i); // This thing is for rest of the elements and index
                }
            } else {
                map.put(nums[i], i);
            }
        }
        return false;

    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,1,2,3};
        int k = 2;
        // boolean result = containsDuplicateTwo(nums, k); // My Approach
        boolean result = containsNearbyDuplicate(nums,k);
        System.out.println("result: " + result);
    }
}


// Brute Force Approach -> T.C -> n*n and S.C -> 1
// Take each element and compare upto k elements ahead of it
// Here T.C -> n*k and S.C -> 1
// =================
// Second Approach -> We can partition the array with the length of k
// and then sort the array and do binary search : nlogk
// =================

// Teachers Approach -> HashMap
class Solution {
    static public boolean containsNearbyDuplicate(int[] nums, int k) {
        // A HashSet is used to maintain the elements within the current window size k.
        // It provides O(1) average time complexity for add, remove, and contains operations.
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            
            // 1. Check for duplicate within the current window:
            // If the current element is already in the set, it means a duplicate
            // exists within the last 'k' elements.
            if (set.contains(nums[i])) {
                return true;
            }
            
            // 2. Add the current element to the set.
            set.add(nums[i]);
            
            // 3. Maintain the sliding window size (k):
            // If the set size exceeds k, it means the element at index (i - k) is
            // now outside the required distance. We remove it to "slide" the window.
            if (set.size() > k) {
                // The element to remove is nums[i - k].
                set.remove(nums[i - k]);
            }
        }
        
        // If the loop completes without finding any duplicates within distance k,
        // return false.
        return false;
    }
}
