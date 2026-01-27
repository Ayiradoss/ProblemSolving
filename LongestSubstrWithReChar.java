public class LongestSubstrWithReChar {
    public static void main(String[] args) {
        String str = "abcdeabc";

        System.out.println(longestSubstrWithReChar(str));
    }
    private static int longestSubstrWithReChar(String str)
    {
        int start = 0;

        int[] count = new int[256];

        int maxLen = 0;

        for(int end = 0; end<str.length(); end++)
        {
            char ch = str.charAt(end);

            if(count[ch] > start)
            {
                start = count[ch];
            }
            count[ch] = end+1;

            maxLen = Math.max(maxLen, end + 1 - start);
        }
        return maxLen;
    }
}
