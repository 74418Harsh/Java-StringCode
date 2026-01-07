 class ComparetwoStringswithoutusingequals{
    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "java";
    
        if (s1.length() != s2.length()) {
            System.out.println("Not equal");
            return;
        }

        int i = 0;
        boolean same = true;

        while (i < s1.length()) {
            if (s1.charAt(i) != s2.charAt(i)) {
                same = false;
                break;
            }
            i++;
        }

        if (same) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Not equal");
        }
    }
}
 