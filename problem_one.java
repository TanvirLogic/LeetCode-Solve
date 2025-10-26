// Time : 1 : 00 : 00 -> Part 1


// LeetCode 1

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class problem_one {

    static public int[] twoSum(int[] nums, int target) {

        // Creating a hashmap to store number and their indices
        Map<Integer, Integer> map = new HashMap<>();

        // Iterating through the array

        for (int i = 0; i < nums.length; i++) {
            // Calculate the complement of the current number
            int complement = target - nums[i];
            // Check if the complement is already in the map
            if (map.containsKey(complement)) {
                // if founds , return the indices of the complement and the current number
                return new int[] { map.get(complement), i }; // Ans
                // map.get -> it will give the value of the key, in here it is index cz, in put
                // we are storing key as the array element and value as the index
            }

            else {
                // Otherwise , add the current number and its index to the map
                map.put(nums[i], i);
                // map.put -> Store objects is key value pair format
            }

        }
        // Retrun and empty array if no solution is found
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] array = { 1, 4, 5, 6, 3, 2, 5 };
        int target = 9;

        // Corrected print statement to display the array contents
        int[] result = twoSum(array, target);
        System.out.println(Arrays.toString(result));
    }

}

// Bruit Force ->

/*
 * First I will check the index in lower then target or not . Then liener search
 * .
 * In this case for checking Time Complexity will be n and for searching it will
 * n ->
 * So total n*n , which is bad
 * ============= This is First Approach ======================
 */

// T.C Time Complexity
/*
 * 
 * First we will sort the value . Then check the first value : So T.C (n)
 * Then If we search the remaining value then we can do binary saerch which has
 * T.C-logn
 * ============= This is Second Approach ======================
 */

/*
 * 
 * We can use hash map -> In hash map or called json , will store the value and
 * index.
 * While storing we will se if the reminder of each value to the target is
 * present in hash map.
 * In hash map the T.C will be 1. For searching every element of the array the
 * T.C will be n.
 * 
 * ============= This is Third Approach ======================
 */
