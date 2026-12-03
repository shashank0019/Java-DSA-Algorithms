public class fourchar {

    public boolean isDigit(char [] arr){
        boolean isFound = false;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>=0 && arr[i]<=9){
                isFound = true;
            }
        }
        return isFound;
    }
    public static void main(String[] args) {
        char [] arr ={'k','i','o','j'};
        fourchar one = new fourchar();
        boolean o = one.isDigit(arr);
        System.out.println(o);
        
    }
    
}
