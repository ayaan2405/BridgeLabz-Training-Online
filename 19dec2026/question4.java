import java.util.*;

public class question4{
    public static void main(String[] args){
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        Map<Integer,Integer> count = new HashMap<>();
        for(int i = 0;i<tags.length;i++){
            count.put(tags[i] , count.getOrDefault(tags[i], 0)+1);
        } 
        for(Map.Entry<Integer,Integer> i:count.entrySet()){
            System.out.println("Tag: "+ i.getKey()  + " Count: "+ i.getValue());
        }
    }
}