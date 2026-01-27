public class StrCompres {
    public static void main(String[] args) {
        String str = "acbb111";  //a3c4b1

        System.out.println(compres(str));
    }
    private static String compres(String str)
    {
        int count = 1;

        StringBuilder sb = new StringBuilder();

        for(int i = 1; i<=str.length(); i++)
        {
            if(i == str.length() || str.charAt(i) != str.charAt(i-1))
            {
                sb.append(str.charAt(i-1)).append(count);

                count = 1;
            }
            else
            {
                count++;
            }
        }
        return sb.toString();
    }
}
