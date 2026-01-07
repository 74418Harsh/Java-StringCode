import java.util.Arrays;
public class Anagram
{
    public static void main(String[]args)
    {
        String s1 = "Listen";
        String s2 ="Silent";
        
        char[] c1 = s1.toLowerCase().toCharArray();
        char[] c2 = s1.toLowerCase().toCharArray();
/* 
  s1 is a String — it has both .toLowerCase() and .toCharArray().
 But char[] (character array) does not have .toLowerCase() method.
 So if you write .toCharArray() first, you'll be working with a char array, and you cannot call .toLowerCase() on that.
        
    Arrays.sort(c1);
    Arrays.sort(c2);
        
     ⚠ Why c1.equals(c2) is false:
because for arrays in Java, equals() is not overridden to check the elements — it still behaves like ==.
It behaves exactly like == because arrays don’t override .equals() — they inherit it from Object.

In Java, arrays inherit equals() from Object class.
This method checks if c1 and c2 are the same object in memory (reference comparison).
Even if they contain same characters, they are two different objects, so it returns false


✅ Why Arrays.equals(c1, c2) works:
Arrays.equals() checks each element inside both arrays.
If all elements match, it returns true.

*/


        
        if(Arrays.equals(c1,c2))
        {
            System.out.println("Strings are anagram");
        }
        else
        {
            System.out.println("Strings are not anagram");
        }
    }
}


//char[] c1 = {'a', 'b', 'c'};
// char[] c2 = {'a', 'b', 'c'};

// System.out.println(c1 == c2);        // false ✅ different objects
// System.out.println(c1.equals(c2));   // false ✅ equals() acts like ==
// System.out.println(Arrays.equals(c1, c2)); // true ✅ compares contents