public class Quicksorting {
    /*
 Quick Sort works by selecting the first element as a pivot.
 Use two pointers, i and j, to rearrange the elements.
 Move i from left to right until an element greater than the pivot is found.
 Move j from right to left until an element smaller than or equal to the pivot is found.
 Swap the elements at i and j if the pointers have not crossed.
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

    public void Quicksss(int[]nums,int l,int h)
    {   if (l >= h) {
        return;
        }
        int i= l;
        int j=h;
        int pivot = nums[l];
        
        while(i<j)
        {
            while(i<=h && nums[i]<=pivot )
            {
                i++;
            }
            while(j>l && nums[j]>pivot)
            {
                j--;
            }
            if(i<j)
            {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j]= temp;
            }


} 
int t = nums[l];
nums[l]  = nums[j];
nums[j]=t; 



Quicksss(nums, l, j-1);
Quicksss(nums, j+1, h);
 }


    
    public static void main(String[] args) {
        int[] nums= {50,80,20,70,30,60,10,40};
        int[] nums1 = {5, 3, 8, 1, 2};
        int[] nums2 = {1, 2, 3, 4, 5};
        int[] nums3 = {5, 4, 3, 2, 1};
        int[] nums4 = {4, 4, 2, 2, 1};
        int[] nums5 = {0, -3, 5, -1, 2};
        int[] nums6 = {9, 1};
        int[] nums7 = {7};
        int[] nums8 = {};
        int[] nums9 = null;
        int[] nums10 = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE};
        int l = 0;
        int h = nums5.length-1;
        Quicksorting ob =  new Quicksorting();
        ob.Quicksss(nums5, l, h);
        for(int arr:nums5){
            System.out.println(arr +" ");

        }
        
        
    }
    
}
