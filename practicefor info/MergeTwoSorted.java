public class MergeTwoSorted{

    public static int[] Merge(int[] arr, int[] arr1){
        int left=0;
        int right = 0;
        int[] result = new int[arr.length+arr1.length];
        int index =0;

        while(left < arr.length && right < arr1.length)
        {
            if(arr[left]<arr1[right]){
                result[index] =arr[left];
                index++;
                left++;
            }else{
                result[index] =arr1[right];
                index++;
                right++;
            }


        }
        while (left < arr.length) {
            result[index++] = arr[left++];
        }

        while (right < arr1.length) {
            result[index++] = arr1[right++];
        }

        return result;

    }
        
    public static void main(String[] args) {
        int[] arr = {1,3,5,7};
        int[] arr1 = {0,2,4,6};
        int[] result = Merge(arr, arr1);
        for(int i =0;i<result.length;i++){
            System.out.print(result[i]);
        }
        
    }
}