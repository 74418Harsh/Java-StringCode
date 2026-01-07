import java.util.*;
public class RemoveDuplicateCharacters {
    
    //Programming : poraming

   // 1) Using java 8
   //2) Using index of
   //3) using character array
   //4) using set interface method

   public static void main(String[] args) {
    
    //1) Using java 8
    String str = "Programming";

   StringBuilder s1 = new StringBuilder();

    str.chars().distinct().forEach(c->s1.append((char)c));
  //  System.out.println(s1);


/*    1️⃣ str.chars()
This converts the string "Programming" into a stream of integer values (each representing the Unicode value of a character).
Example: "Programming" → [80, 114, 111, 103, 114, 97, 109, 109, 105, 110, 103]

2️⃣ .distinct()
Removes duplicate character codes from the stream.
So only the first occurrence of each character remains.
Result: [80, 114, 111, 103, 97, 109, 105, 110]
(which corresponds to P r o g a m i n)

3️⃣ .forEach(c -> s1.append((char)c))
Loops through each unique character code c.
(char)c converts the integer code back to a character.
Then it appends that character to the StringBuilder s1.*/



    //2) Using indexOf method


    for(int i =0;i<str.length();i++)
    {
        char ch = str.charAt(i);
        int idx= str.indexOf(ch,i+1);

        if(idx==-1)
        {
            s1.append(ch);
        }
    }
  //   System.out.println(s1);


    //3) Using Set method
      StringBuilder sb = new StringBuilder();
    Set<Character>st = new LinkedHashSet<>();

    for(int i =0;i<str.length();i++)
    {
        st.add(str.charAt(i));
    }

    for(Character c : st)
    {
        sb.append(c);
    }

    System.out.println(sb);
}


}
