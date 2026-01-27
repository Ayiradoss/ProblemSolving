public class PascalTriangle {
    public static void main(String[] args) {
        int n = 5;

        int spaces = n;

        int num = 1;

        for(int i = 0; i < n; i++)
        {
            for(int s = 0; s < spaces; s++)
            {
                System.out.print(" ");
            }
            num = 1;

            for(int j = 0; j<=i; j++)
            {
                System.out.print(num+ " ");

                num = num*(i-j) / (j+1);
            }
            spaces--;
            System.out.println();
        }
    }
}
