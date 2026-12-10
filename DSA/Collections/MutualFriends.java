package Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;





public class MutualFriends {
    public static void getSlow(String[]list, String[] list2)
    {

    }

    static ArrayList<String> getmutualFrienbdsslow(ArrayList<String> friends1,ArrayList<String> friends2)
    {
        ArrayList<String> mutual = new ArrayList<>();
         for(int i=0; i<friends1.size(); i++){
            for(int j=0; j<friends2.size(); j++){
                if(friends1.get(i).equalsIgnoreCase(friends2.get(j))){
                    mutual.add(friends1.get(i));
                }
            }
        }
        return mutual;
    }
    static ArrayList<String> getmutualFrienbdsfast(ArrayList<String> friends1,ArrayList<String> friends2)
    {
        ArrayList<String> mutual = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
          for(String name1:friends1){
            set.add(name1.toLowerCase());
        }
        for(String name2:friends2){
            if(set.contains(name2.toLowerCase())){
                mutual.add(name2);
            }
        }
        return mutual;
    }
    static ArrayList<String> getMutualFriendsSuperfast(ArrayList<String> friends1, ArrayList<String> friends2) {

    ArrayList<String> mutual = new ArrayList<>();
    HashMap<String, Integer> map = new HashMap<>();

    for (String name1 : friends1) {
        map.put(name1.toLowerCase(), 1);
    }

    for (String name2 : friends2) {
        if (map.containsKey(name2.toLowerCase())) {
            mutual.add(name2);
        }
        
    }

    return mutual;
}

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
         ArrayList<String> list2 = new ArrayList<>();
        list.add("king");
        list.add("shashi");
        list.add("man");
        list.add("maker");
        System.out.println(list);
        list2.add("man");
        list2.add("boss");
        list2.add("big");
        list2.add("shashi");
        System.out.println(list2);
        ArrayList<String> val = getmutualFrienbdsslow(list,list2);
        System.out.println(val);

        ArrayList<String> value = getmutualFrienbdsfast(list,list2);
        System.out.println(value);

        ArrayList<String> result = getMutualFriendsSuperfast(list,list2);
        System.out.println(result);

        //contains methos in hashset and hashmap in best and aaverage case can search data in O(1) time complexity
        //in worst case the time complexity is O(nlogn)


       


        
    }
    
}
