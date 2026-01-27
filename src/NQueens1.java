import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens1 {
    public static void main(String[] args) {
        int n = 4;

        List<List<String>> list = new ArrayList<>();

        char[][] grid = new char[n][n];

        for(char[] g : grid)
        {
            Arrays.fill(g, '.');
        }

        int row = 0;

        bt(row, grid, list, n);

        System.out.print(list);

    }
    public static void bt(int row, char[][] grid, List<List<String>> list, int n)
    {
        if(row == n)
        {
            List<String> sol = new ArrayList<>();

            for(char[] a : grid)
            {
                sol.add(new String(a));
            }
            list.add(sol);


        }
        for(int col = 0; col < n; col++)
        {
            if(isSafe(row, col, grid, n))
            {
                grid[row][col] = 'Q';

                bt(row+1, grid, list, n);

                grid[row][col] = '.';
            }
        }

    }
    public static boolean isSafe(int row, int col, char[][] grid, int n)
    {
        for(int i = row - 1; i>=0; i--)
        {
            if(grid[i][col] == 'Q')
            {
                return false;
            }
        }
        for(int i = row - 1, j = col - 1; i>= 0 && j >= 0; i--, j--)
        {
            if(grid[i][j] == 'Q')
            {
                return false;
            }
        }
        for(int i = row - 1, j = col + 1; i>= 0 && j < n; i--, j++)
        {
            if(grid[i][j] == 'Q')
            {
                return false;
            }
        }
        return true;
    }
}