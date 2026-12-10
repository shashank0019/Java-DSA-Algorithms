import java.util.HashSet;

public class TwoSum {

    public static void TwoSum(int[] arr, int key)
    {
        HashSet<Integer> set = new HashSet<>();

        for(int num:arr){
            int complement = key - num;

            if(set.contains(complement)){

                System.out.println(complement+" "+num);
                return;


            }
            set.add(num);
        }

    }


    public static void main(String[] args) {
        int [] arr ={2,5,7,3};
        int key = 9;
        TwoSum(arr,key);
        
    }
    
}
