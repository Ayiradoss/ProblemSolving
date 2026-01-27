public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {5,5,5};

        System.out.println(secondLarge(arr));
    }
    private static int secondLarge(int[] arr)
    {
        if(arr.length == 0)
        {
            return -1;
        }
        int max = Integer.MIN_VALUE;

        int secLarge = 0;

        for(int num : arr)
        {
            if(max < num)
            {
                secLarge = max;

                max = num;
            }
            else if(secLarge < num && num != max)
            {
                secLarge = num;
            }
        }
        if(secLarge == Integer.MIN_VALUE)
        {
            return max;
        }

        return secLarge;
    }
}
