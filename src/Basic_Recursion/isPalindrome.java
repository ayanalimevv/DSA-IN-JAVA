package Basic_Recursion;

public class isPalindrome {
    public static void main(String[] args) {
        String simpleString = convertToSimpleString("A man, a plan, a canal: Panama");
        System.out.println(isPalindrome(simpleString,0,simpleString.length()-1));
    }
    public static boolean isPalindrome(String s,int n,int m){
        if(m >= n) return true;
        if(s.charAt(n)!=s.charAt(m)) return false;
        return isPalindrome(s,n+1,m-1);
    }

    public static String convertToSimpleString(String s){
        String noWhitespace = s.replaceAll("\\s+", "");

        // Remove all non-alphanumeric characters (except whitespace if not already removed)
        // The regex "[^a-zA-Z0-9]" matches any character that is NOT an uppercase letter,
        // a lowercase letter, or a digit.
        String cleanedString = noWhitespace.replaceAll("[^a-zA-Z0-9]", "");
        String lowerCaseString = cleanedString.toLowerCase();

        return lowerCaseString;
    }
}
