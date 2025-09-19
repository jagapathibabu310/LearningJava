package DSA.SortingAlgorithms;

public class SelectionSortExample
{
//    Find the small element and move the correct position
    // Time Complexity : 0(n2)
    public static void main(String[] args)
    {
        int[] nums = {5,3,6,8,2};
        int temp = 0;
        int minIndex = -1;

        System.out.println("Before Sorting");
        for(int num : nums)
            System.out.print(num + " ");


        for(int i =0; i< nums.length-1; i++)
        {
            minIndex = i;
            for(int j =i; j< nums.length; j++)
            {
                if(nums[minIndex] > nums[j])
                    minIndex = j;
            }
            temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }

        System.out.println();
        System.out.println("After Sorting");
        for(int num : nums)
            System.out.print(num + " ");

    }
}
