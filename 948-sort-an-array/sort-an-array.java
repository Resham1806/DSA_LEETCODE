class Solution {

    // Main method: starts Merge Sort and returns the sorted array
    public int[] sortArray(int[] nums) {

        // Call mergeSort for the entire array
        mergeSort(nums, 0, nums.length - 1);

        return nums;
    }

    // Method 1: Divide the array into smaller halves
    public void mergeSort(int[] nums, int left, int right) {

        // If only one element or no elements, stop dividing
        if (left >= right) {
            return;
        }

        // Find the middle index
        int mid = left + (right - left) / 2;

        // Sort the left half
        mergeSort(nums, left, mid);

        // Sort the right half
        mergeSort(nums, mid + 1, right);

        // Merge both sorted halves
        merge(nums, left, mid, right);
    }

    // Method 2: Merge two sorted halves into one sorted part
    public void merge(int[] nums, int left, int mid, int right) {

        // Create a temporary array to store sorted elements
        int[] temp = new int[right - left + 1];

        // i points to the first element of the left half
        int i = left;

        // j points to the first element of the right half
        int j = mid + 1;

        // k points to the next empty position in temp
        int k = 0;

        // Compare elements from both halves
        while (i <= mid && j <= right) {

            // If left element is smaller or equal, copy it
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            }

            // Otherwise, copy the right element
            else {
                temp[k++] = nums[j++];
            }
        }

        // Copy remaining elements from the left half
        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        // Copy remaining elements from the right half
        while (j <= right) {
            temp[k++] = nums[j++];
        }

        // Copy sorted elements from temp back into nums
        for (int x = 0; x < temp.length; x++) {
            nums[left + x] = temp[x];
        }
    }
}