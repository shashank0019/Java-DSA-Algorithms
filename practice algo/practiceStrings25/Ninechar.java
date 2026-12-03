public class Ninechar {

   public int FindWordsBtSpaces(char[] arr)
   {
    int count =0;
    for(int i =0;i<arr.length;i++)
    {
        if(arr[i]==' ')
        {
            count++;

        }
    }
    return count+1;
   }

    public static void main(String[] args) {

        char[] arr ={'I',' ','l','o','v','e',' ','J','a','v','a'};
        Ninechar one = new Ninechar();
        int result = one.FindWordsBtSpaces(arr);
        System.out.println(result);
        
    }
    
}
