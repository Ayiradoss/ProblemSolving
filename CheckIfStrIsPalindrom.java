public class CheckIfStrIsPalindrom {
    public static void main(String[] args) {
        String str = "   ab1234321";

        System.out.println(palindromic(str));
    }
    private static boolean palindromic(String str)
    {

        if(str.length() == 0 || str.length() == 1)
        {
            return true;
        }
        int left = 0;

        int rigth = str.length()-1;

        while(left < rigth)
        {
            if(!Character.isAlphabetic(str.charAt(left)))
            {
                left++;
            }
            else if(!Character.isAlphabetic(str.charAt(rigth)))
            {
                rigth--;
            }
            else if(Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(rigth)))
            {
                return false;
            }
            else
            {
                left++;

                rigth--;
            }
        }
        return  true;
    }
}
