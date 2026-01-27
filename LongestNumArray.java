public class LongestNumArray {
    public static void main(String[] args) {
        int[] arr = {1,5,8,1,9,71,19,19};

        System.out.println(longestArrayNum(arr));
    }
    private static String longestArrayNum(int[] arr)
    {

        int max = 0;

        for(int n : arr)
        {
            if(n > max)
            {
                max = n;
            }
        }
        int[] count = new int[max+1];

        for(int i : arr)
        {
            count[i]++;
        }
        StringBuilder sb = new StringBuilder();

        for(int i = count.length-1; i>=0; i--)
        {
            while(count[i] > 0)
            {
                sb.append(i);

                count[i]--;
            }
        }
        return sb.toString();
    }
}
