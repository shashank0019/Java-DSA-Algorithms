import java.util.Arrays;

public class Eightchar {


    public char[] replacedByUnder(char[] arr)
    {
        int j =0;
        for(int i =0;i<arr.length;i++)
        {

            if(arr[i]== ' '){
                arr[i] = '_';
            }
            arr[j] = arr[i];

        }
        return arr;
    }
    public static void main(String[] args) {
        char [] arr ={'h','i',' ','t','h','e','r','e'};
        Eightchar one = new Eightchar();
        char [] o = one.replacedByUnder(arr);
        System.out.println(Arrays.toString(o));
        
    }
    
}
