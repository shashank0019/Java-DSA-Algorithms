import java.util.Arrays;

public class one {

    public static int[] consAndVowels(char[] nums)
    {
        int vowels =0;
        int consonants =0;
        for(int i =0;i<nums.length;i++)
        {
            char ch = Character.toLowerCase(nums[i]);
            if(ch =='a'||ch=='e'||ch =='i'||ch=='o'||ch=='u')
            {
                vowels++;
            }else if(ch >= 'a' && ch <= 'z') {
              consonants++;
              }

        }
        return new int[]{vowels, consonants};

    }



    public static void main(String[] args) {
        char[] arr1 = {'a', 'b', 'c', 'd', 'e'};
        char[] arr2 = {'A', 'B', 'C', 'D'};
        char[] arr3 = {'a'};
        char[] arr4 = {};
        char[] arr5 = {'a', 'a', 'b', 'b', 'c'};
        char[] arr = {'a', 'b', 'c', 'a', 'd', 'b'};

        int [] re = consAndVowels(arr3);
        System.out.println(Arrays.toString(re));
        
    }
    
}
