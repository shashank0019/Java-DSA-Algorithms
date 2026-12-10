import java.util.HashMap;

public class AnagramCheck {

    public static boolean isAnagram(String S , String L)
    {

    HashMap<Character,Integer> map1 = new HashMap<>();
    HashMap<Character,Integer> map2 = new HashMap<>();

        boolean isfound= false;
        if(S.length() != L.length()){//here we check both length if length is differnt it si not a anagram
            isfound = false;
        
        }
        char[] ch1 = S.toCharArray();
        char[] ch2 = L.toCharArray();
        for(char num1:ch1)
        {
            map1.put(num1,map1.getOrDefault(num1,0)+1);//here pushing of characters into map1
        }
         for(char num2:ch2)
        {
            map2.put(num2,map2.getOrDefault(num2,0)+1);//here pushing of characters into map2
        }

        if(map1.equals(map2) ){//checking both are equal
            return isfound = true;
        }
        return isfound;


    }
    public static void main(String[] args) {

        String S = "silent";
        String L = "listen";
        boolean re = isAnagram(S, L);
        System.out.println(re);
        
    }
    
}
