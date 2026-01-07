import java.util.*;
public class CountChar {   
    //test -> t=2,e=1,s=1
    public static void main(String[] args) {
        String s = "test";
        getCharCount(s);
    }

   public static void getCharCount(String s){
     Map<Character,Integer> charMap = new HashMap<Character,Integer>();
     char[]strArray= s.toCharArray();

     for(char c:strArray){
            if(charMap.containsKey(c)){
                charMap.put(c,charMap.get(c)+1);
               
            } else{
                    charMap.put(c,1);
                }
     }
        System.out.println(charMap);
    }
}
