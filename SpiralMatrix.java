public class SpiralMatrix {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},{5,6,7,8}, {9,10,11,12}, {13,14,15,16}};

        int rowStart = 0, colStart = 0;

        int rowEnd = arr.length, colEnd = arr[0].length;

        while(rowStart < rowEnd && colStart < colEnd)
        {
            for(int i = colStart; i < colEnd; i++)
            {
                System.out.print(arr[rowStart][i]+" ");
            }
            rowStart+=1;

            for(int i = rowStart; i < rowEnd; i++)
            {
                System.out.print(arr[i][colEnd-1]+" ");
            }
            colEnd -= 1;

            for(int i = colEnd-1; i >= colStart; i--)
            {
                System.out.print(arr[rowEnd-1][i]+" ");
            }
            rowEnd -= 1;

            for(int i = rowEnd-1; i >= rowStart; i--)
            {
                System.out.print(arr[i][colStart]+" ");
            }
            colStart += 1;
        }
    }
}