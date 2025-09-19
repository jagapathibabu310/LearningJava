package DSA.SortingAlgorithms;


/*
        Insertion sort:
            It means take the smallest element and put it in the first place in the right position.
            Here we shift the elements.
            For example, if we are playing cards,we get the random cards then we shift and put it in the right position.
        Time Complexity: O(n²) (Good for small, nearly sorted lists)
 */
public class InsertionSortExample
{
    public static void main(String[] args)
    {
        int[] nums = {4,3,5,2,6,8};

        System.out.println("Before Sorting");
        for(int num : nums)
        {
            System.out.print(num + " ");
        }

        for(int i = 1; i< nums.length;i++)
        {
            int key = nums[i];
            int j = i-1;
            while (j>=0 && nums[j] > key)
            {
                nums[j+1] = nums[j];
                j--;
            }
            nums[j+1] = key;
        }
        System.out.println();
        System.out.println("After Sorting");
        for(int num : nums)
        {
            System.out.print(num + " ");
        }
    }
}
