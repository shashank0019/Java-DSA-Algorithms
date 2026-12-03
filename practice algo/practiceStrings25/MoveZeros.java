import java.util.Arrays;

public class MoveZeros {

    public int[] MoveZroesToEnd(int[] arr)
    {

        if(arr == null || arr.length==0)
        {
            return null;
        }

        int j =0;
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i] != 0)
            {
                arr[j] =arr[i];
                j++;
            }
        }
        while(j<arr.length)
        {
            arr[j]=0;
            j++;
        }
        return arr;
    }
    public static void main(String[] args) {

        int[] arr ={0,0,0,5,4,9};
        int[] arr1 ={0,0,0,0,0};
        int[] arr2 ={-1,-2,-3,-4,0};
        int[] arr3 = null;
        MoveZeros one = new MoveZeros();
        int [] re = one.MoveZroesToEnd(arr);
        System.out.println(Arrays.toString(re));

        }
        
    }
    

