// Problem: Reverse an Array
// Given an array, reverse its elements in place.
// Approach: Use two pointers, one at the start and one at the end.
//           Swap the two elements, then move the pointers towards each other
//           until they meet in the middle.
// Time: O(n)  Space: O(1)

import java.util.Arrays;

public class ReverseArray {

    static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
        System.out.println(Arrays.toString(arr)); // [5, 4, 3, 2, 1]

        int[] arr2 = {10, 20, 30, 40};
        reverse(arr2);
        System.out.println(Arrays.toString(arr2)); // [40, 30, 20, 10]
    }
}
