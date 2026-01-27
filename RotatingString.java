public class RotatingString {
    public static void main(String[] args) {
        String str1 = "abcdef";

        String str2 = "fabcde";

        System.out.println(rotatingStr(str1, str2));
    }
    public static boolean rotatingStr(String str1, String str2)
    {

        if(str1.length() != str2.length())
        {
            return false;
        }
        //String str = str1+str1;

        return (str1+str1).contains(str2);
    }
}
