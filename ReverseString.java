import java.util.*;
class ReverseString
{
    public static void main(String[] args) 
    {
   /*   System.out.println("Enter a String :");
        Scanner sc = new Scanner(System.in);
        String s1 = "Iliyas";
        String Reverse = "";
        for(int i =s1.length()-1;i>=0;i-- )
        {
            Reverse = Reverse+s1.charAt(i);
      }
        System.out.println(Reverse);

        
     String s1="Hello";
      char ch[] = s1.toCharArray();
      for (int i = ch.length-1; i>=0 ; i-- )
     {
        System.out.print(ch[i]+" ");
      }    



    int length = s1.length();
     for(int i = s1.length()-1;i>=0;i--)
     {
         System.out.print(s1.charAt(i)+" ");
     }
     }
}    */

         String str = "Harsh";
         char[] arr = str.toCharArray();

         int start = 0;
         int end = arr.length - 1;

        //  h   a   r   s   h        

         while (start < end) {
             char temp = arr[start];
             arr[start] = arr[end];
             arr[end] = temp;

             start++;
             end--;
         }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }
  }


