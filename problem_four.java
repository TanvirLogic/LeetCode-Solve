
import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * LeetCode 242: Valid Anagram
 *
 * Description: Determine if one string is an anagram of another. Two strings
 * are anagrams if one can be formed by rearranging the letters of the other,
 * using each character the same number of times.
 *
 * What is an anagram? An anagram is a permutation of the characters of a
 * string. All characters and their counts in the first string must appear
 * exactly the same number of times in the second string.
 *
 * Example: - s = "anagram" - t = "nagaram" These are anagrams because t is a
 * rearrangement of s and both have the same frequency of each character: {a:3,
 * n:1, g:1, r:1, m:1}.
 *
 * Non-example: - s = "rat" - t = "car" These are not anagrams because the
 * character counts differ (t has 'c' instead of 't').
 *
 * Notes / Hints: - If lengths differ, the strings cannot be anagrams. - Common
 * approaches: 1) Sort both strings and compare (O(n log n) time, O(n)
 * additional space). 2) Count character frequencies (e.g., int[26] for
 * lowercase English letters) and compare counts (O(n) time, O(1) extra space
 * for fixed alphabet).
 *
 * Expected method signature: boolean isAnagram(String s, String t)
 *
 */
// LeetCode -> 242. Valid Anagram
// This idea is from me and the solve looks very simple for me. 
// The complexity is O(n log n) due to sorting and space complexity is O(1) if we ignore the input storage.
public class problem_four {

    static boolean checkAnagram(String s, String t) {

        if (s.length() == t.length()) {
            String first = s.toLowerCase();
            String second = t.toLowerCase();
            char[] charArray1 = first.toCharArray();
            // System.out.println(charArray1);
            Arrays.sort(charArray1);
            // System.out.println(charArray1);

            //
            char[] charArray2 = second.toCharArray();
            // System.out.println(charArray2);
            Arrays.sort(charArray2);
            // System.out.println(charArray2);

            return Arrays.equals(charArray1, charArray2);
        } else {
            return false;
        }

    }

    public static void main(String[] args) {
        boolean result = checkAnagram("BRo", "rOsB");
        System.out.println(result);
    }
}

// What is anagram : 
// Bruit Forece
// Other Solutions:
// Optimal solution using character frequency counting
// Time complexity: O(n), Space complexity: O(1)
class OptimalAnagramSolution {

    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        } else {

            // Normalize to lowercase to handle mixed case input
            s = s.toLowerCase();
            t = t.toLowerCase();

            int[] charCount = new int[26];

            for (int i = 0; i < s.length(); i++) {
                charCount[s.charAt(i) - 'a']++;
                charCount[t.charAt(i) - 'a']--;
            }

            for (int i = 0; i < charCount.length; i++) {
                if (charCount[i] != 0) {
                    return false;
                }

            }

        }
        return true;

    }
}

/* 
         Iterate over both strings together:
         - For each character in s we increment its slot in charCount.
         - For the corresponding character in t we decrement its slot.
         This way matching characters cancel out. After this loop,
         charCount[c - 'a'] holds (count_in_s - count_in_t) for each letter.
         
         Then we scan charCount: if any entry is non-zero the strings
         have different character frequencies, so they are not anagrams.
         If all entries are zero we return true.
 */
