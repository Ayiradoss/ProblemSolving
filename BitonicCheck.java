public class BitonicCheck {
    public static void main(String[] args) {
        int[] arr = {1,3,8,12,4,2};

        System.out.println(bitonicCheck(arr));
    }
    private static int bitonicCheck(int[] arr){
        int left = 0;

        int rigth = arr.length-1;

        while(left <= rigth)
        {
            int mid = (left + rigth) / 2;

            if(arr[mid] > arr[mid-1] && arr[mid] > arr[mid+1])
            {
                return arr[mid];
            }
            else if(arr[mid] < arr[mid-1])
            {
                rigth = mid - 1;
            }
            else
            {
                left = mid + 1;
            }
        }
        return -1;
    }
}
