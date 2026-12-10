package DSA.Collections;

import java.util.HashSet;

public class Duplicates {

    public static int [] FindDuplicates(int[ ] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int num:arr){
            if(set.contains(num))
            {
                return new int[]{num};
                
            }
            set.add(num);
        }
        return new int[]{};

    }
    public static void main(String[] args) {
        int[] arr ={3,11,2,3,7,6,7};
       int[] result =  FindDuplicates(arr);
       for(int i=0;i<result.length;i++)
       {
        System.out.println(result[i]);
       }
        
    }
    
}
