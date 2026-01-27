public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {1,4,7,6,0,2,3};

        int n = arr.length;

        int total = n*(n+1)/2;

        System.out.println(findmisnum(arr, total));
    }
    private static int findmisnum(int[] arr, int total)
    {
        if(arr.length <= 1)
        {
            return 0;
        }
        int sum = total;
        for(int num : arr)
        {
            sum -= num;
        }
        return sum;
    }
}
