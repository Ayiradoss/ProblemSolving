import java.util.Arrays;

public class NQueens2 {
    static int count = 0;
    public static void main(String[] args) {
        int n = 4;

        char[][] grid = new char[n][n];

        for(char[] a : grid)
        {
            Arrays.fill(a, '.');
        }
        bt(0, grid, n);

        System.out.print(count);
    }
    public static void bt(int row, char[][] grid, int n)
    {
        if(row == n)
        {
            count++;

            return;
        }
        for(int col = 0; col < n; col++)
        {
            if(isSafe(grid, row, col, n))
            {
                grid[row][col] = 'Q';

                bt(row+1, grid, n);

                grid[row][col] = '.';
            }
        }
    }
    public static boolean isSafe(char[][] grid, int row, int col, int n)
    {
        for(int i = row - 1; i >= 0; i--)
        {
            if(grid[i][col] == 'Q')
            {
                return false;
            }
        }
        for(int i = row - 1, j = col - 1; i>=0 && j >= 0; i--, j--)
        {
            if(grid[i][j] == 'Q')
            {
                return false;
            }
        }
        for(int i = row - 1, j = col + 1; i>=0 && j < n; i--, j++)
        {
            if(grid[i][j] == 'Q')
            {
                return false;
            }
        }
        return true;
    }
}