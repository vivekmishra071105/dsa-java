// Problem: Largest Element in an Array
// Given an array, find the largest element.
// Approach: Assume the first element is the largest, then scan the rest
//           of the array and update the maximum whenever a bigger value is found.
// Time: O(n)  Space: O(1)

public class LargestElement {

    static int findLargest(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {3, 7, 2, 9, 5};
        System.out.println(findLargest(arr)); // 9

        int[] arr2 = {-4, -1, -8};
        System.out.println(findLargest(arr2)); // -1
    }
}
