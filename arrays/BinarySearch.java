// Problem: Binary Search
// Given a SORTED array and a target value, return the index of the target,
// or -1 if the target is not present.
// Approach: Compare the target with the middle element. If it matches, return it.
//           If the target is smaller, search the left half; if larger, search the right half.
//           Repeat until the search range is empty.
// Time: O(log n)  Space: O(1)

public class BinarySearch {

    static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;   // target is in the right half
            } else {
                high = mid - 1;  // target is in the left half
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 56};

        System.out.println(binarySearch(arr, 23)); // 5
        System.out.println(binarySearch(arr, 2));  // 0
        System.out.println(binarySearch(arr, 56)); // 7
        System.out.println(binarySearch(arr, 10)); // -1
    }
}
