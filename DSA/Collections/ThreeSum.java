package DSA.Collections;

import java.util.Arrays;
import java.util.HashSet;

public class ThreeSum {

    public static int[] Threeesum(int[] arr)
    {
        for(int i =0;i<arr.length;i++)
        {
            HashSet<Integer> set = new HashSet<>();
            for(int j=i+1;j<arr.length;j++)
            {
                int complement = -(arr[i]+arr[j]);

                if(set.contains(complement)){
                    return new int[]{i,j,complement};
                }
                set.add(arr[j]);
            }
           
        }
        return new int[]{};

    }
    public static void main(String[] args) {

        int [] arr = {-5,10,0,6,-5};
        int[] result = Threeesum(arr);
        for(int i =0;i<result.length;i++)
        {
        System.out.println(result[i]);
        }
        
    }
    
}
