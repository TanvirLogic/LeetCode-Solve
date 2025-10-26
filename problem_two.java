// LeetCode 217

import java.util.HashSet;

// import java.util.HashMap;
// import java.util.Map;
//  // This is my solve , There T.C -> n and S.C -> n -> Cz used another data structer which is map
// public class problem_two {
//      static public boolean doubleNumberCheck(int[] nums) {
//         // Creating a hashmap to store number and their indices
//         Map<Integer, Integer> map = new HashMap<>();
//         // Iterating through the array
//         for (int i = 0; i < nums.length; i++) {
//             if(map.containsKey(nums[i])){
//                 return true;
//             }
//             else{
//                 map.put(nums[i], i);
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] nums = {1,1,1,3,3,4,3,2,4,2};
//         boolean result = doubleNumberCheck(nums);
//         System.out.println(result);
//     }
// }
// This is my solve , There T.C -> n and S.C -> n -> Cz used another data structer which is map
// Teachers Solve
// Bruit Force -> 1. We will take the first value and check every single value is equal or not
// But issue will be T.C (n*n)
// Second Approach : First sort then check every value with their next value (nlogn)
// Fastest Approach : HashSet 
public class problem_two {

    static public boolean containsDuplicate(int[] nums) {

        // Creating a hash set to store seen numbers
        HashSet<Integer> seenNumbers = new HashSet<>();

        // Iterating through the array
        for (int i = 0; i < nums.length; i++) {
            
            // Check if the current number is already in the set
            if (seenNumbers.contains(nums[i])) {
                // If it is, we found a duplicate
                return true;

            } else {
                // If it's not, add it to the set
                seenNumbers.add(nums[i]);
            }
        }

        // If the loop completes without finding a duplicate, return false
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {3, 4, 5, 6, 6, 7};
        boolean result = containsDuplicate(nums);
        System.out.println(result);
    }

}
