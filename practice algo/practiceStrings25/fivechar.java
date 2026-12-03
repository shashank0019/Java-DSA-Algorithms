import java.util.Arrays;

public class fivechar {

    public char [] FirstAndLast(char[] arr){
        int j =0;
        for(int i =0;i<arr.length;i++)
        {
            if(i ==0 || i == arr.length-1 ){
                arr[j] = arr[i];
                j++;



            }
        }
        return Arrays.copyOf(arr, j);
    }
    
    public static void main(String[] args) {

        char [] arr ={'k','i','n','g'};
        fivechar one = new fivechar();
        char [] a = one.FirstAndLast(arr);
        System.out.println(Arrays.toString(a));
        
    }
    
}
