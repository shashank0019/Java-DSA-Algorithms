public class sevenchar {


    public boolean isSecrect(char[] arr){
        boolean isTrue = false;
        int count =0;
        int digit =0;
        for(int i =0;i<arr.length;i++){
            char ch = Character.toUpperCase(arr[i]);

            if(ch>=65 && ch<=91)
            {
                count++;
            }else{
                digit++;
            }
        }
        if(count == 7 && digit == 1){
            isTrue = true;
        }
        return isTrue;
    }
    public static void main(String[] args) {

        char[] arr = {'s','e','c','r','e','t','9','x'};
        sevenchar one = new sevenchar();
        boolean result = one.isSecrect(arr);
        System.out.println(result);
        
    }
    
}
