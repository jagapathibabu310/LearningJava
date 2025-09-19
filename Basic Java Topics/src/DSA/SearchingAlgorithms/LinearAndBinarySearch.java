package DSA.SearchingAlgorithms;

public class LinearAndBinarySearch
{
/*

    What is linear search?
      In linear search, it will check the value one by one at every index, once the value is matched, it will
          return the value or index.

      Time Complexity: O(n) (Slow for large data)


    What is Binary search?
      In binary search first it will store a sorted format, it will divide the array by based on starting and ending.
      It will calculate the middle value by [middle = starting + ending / 2],
      then it will check the target value is greater or lesser, and it will skip the remaining part of the array.

    Time Complexity: O(log n) (Faster than linear search)

    Note: binary search is better than linear search because it removes the half of array in the first iteration only
          then it is very easy to search the element or value in the remaining array.

    If the data is increased, it should not increase the time.

 */

//  LinearSearch Example:

    public static void main(String[] args) {


        int[] nums = {3, 5, 7, 9, 11, 13};
        int target = 11;
        System.out.println("Element found at index : " + linearSearch(nums, target));
        System.out.println("Element found at index : " + binarySearch(nums, target));
    }

    public static int linearSearch(int[] nums, int target) {
        for (int i =0; i< nums.length; i++)
        {
            if(target == nums[i]) return i;
        }
        return -1;
    }

//    BinarySearch Example
    public static int binarySearch(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length-1;

        while (left <=right){
            int mid = (left + right) /2;

            if(nums[mid] == target){
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid +1;
            }
            else
                right = mid-1;
        }
        return -1;
    }
}
