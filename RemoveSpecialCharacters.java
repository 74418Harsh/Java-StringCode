public class RemoveSpecialCharacters {

    public static void main(String[] args) {
        String str1="$fhf*#%^hffsfsgsdh";

        //1) replaceAll() method

       String plainStr=  str1.replaceAll("[^a-zA-Z0-9]","");

                //The ^ inside the bracket means “not these characters”
                //If you don’t use the ^ inside the square brackets [],
                //then the regex means “match these characters”, not “exclude them.

                //       👉 Without ^
                // str1.replaceAll("[a-zA-Z0-9]", "");
                // → removes letters and digits,
                // → keeps only special characters.


                // 👉 With ^
                // str1.replaceAll("[^a-zA-Z0-9]", "");
                // → removes special characters,
                // → keeps only letters and digits.


                // ^ is only used in regex, not for whitespaces.
        System.out.println(plainStr);
    }
    
}
