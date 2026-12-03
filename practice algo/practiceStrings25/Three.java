import java.util.Arrays;

public class Three{

    public static char []  ToLowercase(char [] charr){


        if(charr == null || charr.length ==0)
        {
            return null;
        }
        for(int i =0;i<charr.length;i++){
           charr[i]= Character.toLowerCase(charr[i]);


        }
        return charr;
    }
    public static void main(String [] args){

        char [] arr ={'C','O','D','E'};
        char [] arr1 = {};
        char[] arr2 =null;
        char [] re =ToLowercase(arr);
        System.out.println(Arrays.toString(re));


    }
}