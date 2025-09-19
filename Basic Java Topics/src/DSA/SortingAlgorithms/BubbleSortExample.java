package DSA.SortingAlgorithms;

public class BubbleSortExample
{
//    Bubble sort is not efficient, but simple to understand
//    Time Complexity : o(n2)

//    swapping the two numbers until the process is completed
    public static void main(String[] args)
    {
        int[] nums = {4,2,5,1,7,8};
        int temp = 0;
        int size = nums.length;

        System.out.println("Before Sorting");
        for(int num : nums)
            System.out.print(num + " ");

        for(int i=0; i<size; i++) {
//          size-i-1 is not for last iteration because previous iteration only the array is sorted
            for(int j=0; j<size-i-1; j++){
                if(nums[j] > nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }

            }
        }

        System.out.println();
        System.out.println("After Sorting");
        for(int num : nums)
            System.out.print(num + " ");

    }
}
