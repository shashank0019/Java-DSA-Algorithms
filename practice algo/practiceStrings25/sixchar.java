public class sixchar {


    public int CountCapital(char [] arr)
    {
         int count =0;
         for(int i =0;i<arr.length;i++)
         {
            if(arr[i]>=65 && arr[i]<=91){
                count++;
            }
         }
         return count;

    }
    public static void main(String[] args) {

        char [] arr ={'a','b','c','A','b','V'};
        sixchar one = new sixchar();
        int re = one.CountCapital(arr);
        System.out.println(re);
        
    }
    
}
