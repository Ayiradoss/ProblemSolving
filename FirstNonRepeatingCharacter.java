public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "Dassdass";

        System.out.println(firstNonReChar(str));
    }
    private static Character firstNonReChar(String str)
    {
        int[] count = new int[256];

        for(int i = 0; i<str.length(); i++)
        {
            count[str.charAt(i)]++;
        }
        for(int i = 0; i<str.length(); i++)
        {
            if(count[str.charAt(i)] == 1)
            {
                return str.charAt(i);
            }
        }
        return null;
    }
}
