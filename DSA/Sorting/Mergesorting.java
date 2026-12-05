
import java.util.Arrays;

public class Mergesorting {
    /*
 Quick Sort works by selecting one element as a pivot.
 Rearrange the array so that elements smaller than the pivot
 are placed on the left side and elements greater than the pivot
 are placed on the right side.
 Place the pivot in its correct sorted position.
 Then recursively apply Quick Sort to the left and right portions.
 Repeat until the entire array is sorted.

 Time Complexity:
 Best Case: O(n log n)
 Average Case: O(n log n)
 Worst Case: O(n²)

 Space Complexity:
 Average Case: O(log n) due to recursion stack.
 Worst Case: O(n) due to recursion stack.
*/

    public static void mergeSort(int[] nums, int low, int high) {

        // Base condition
        if (low >= high) {
            return;
        }

        // Find middle
        int mid = low + (high - low) / 2;

        // Divide left half
        mergeSort(nums, low, mid);

        // Divide right half
        mergeSort(nums, mid + 1, high);

        // Merge both halves
        merge(nums, low, mid, high);
    }

    public static void merge(int[] nums, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        // Compare and insert smaller elements
        while (i <= mid && j <= high) {

            if (nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            } else {
                temp[k] = nums[j];
                j++;
            }

            k++;
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }

        // Copy remaining right elements
        while (j <= high) {
            temp[k] = nums[j];
            j++;
            k++;
        }

        // Copy sorted elements back
        for (int x = 0; x < temp.length; x++) {
            nums[low + x] = temp[x];
        }
    }

    public static void main(String[] args) {

        int[] nums = {5, 3, 8, 1, 2};

        mergeSort(nums, 0, nums.length - 1);

        System.out.println(Arrays.toString(nums));
    }
}
