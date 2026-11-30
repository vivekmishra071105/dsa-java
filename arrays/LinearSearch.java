// Problem: Linear Search
// Given an array and a target value, return the index of the target,
// or -1 if the target is not present.
// Approach: Scan the array from left to right and compare each element
//           with the target. Return the index of the first match.
// Time: O(n)  Space: O(1)

public class LinearSearch {

    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 8, 15, 16, 23, 42};

        System.out.println(linearSearch(arr, 16)); // 3
        System.out.println(linearSearch(arr, 4));  // 0
        System.out.println(linearSearch(arr, 99)); // -1
    }
}
