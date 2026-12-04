public class ReverseAnArray {


    public static int[] ReverseArray(int[] arr)
    {
        int left =0;
        int right = arr.length-1;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;

    }

    public static boolean isPalindrome(int[] arr)
    {
        boolean isFound = false;
        int left =0;
        int right = arr.length-1;

         while(left<right){
            if(arr[left] == arr[right]){
                isFound = true;
            }
            left++;
            right--;
        }

        return isFound;

        

        
    }
    public static void main(String[] args) {

        int[] arr  ={1, 2, 3, 4, 5};
        int []king =ReverseArray(arr);
        for(int i =0;i<king.length;i++){
            System.out.print(king[i] +" ");
            
        }

        int[] arr1  ={1, 2, 3, 2, 1};

        boolean one = isPalindrome(arr1);
        System.out.println();
        System.out.println(one);
        
    }
    
}
