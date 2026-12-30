class Solution {
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n=maze.length;
        int i=0,j=0;
        boolean[][] visited = new boolean[n][n];
        if(maze[i][j]==0)return new ArrayList<>();
        ArrayList<String> res=new ArrayList<>();
        StringBuilder s=new StringBuilder();
        f(maze,i,j,res,s,visited);
        return res;
    }
    void f(int[][]maze , int i , int j , ArrayList<String> res , StringBuilder s,boolean[][] visited){
       
        int n = maze.length;
                int m = maze[0].length;

                // Out of bounds, blocked cell, or already visited
                if (i < 0 || j < 0 || i >= n || j >= m || maze[i][j] == 0 || visited[i][j]) {
                    return;
                }

                // Reached destination
                if (i == n - 1 && j == m - 1) {
                    res.add(s.toString());
                    return;
                }

                // Mark current cell as visited
                visited[i][j] = true;

                // Explore in D, L, R, U order for lexicographically sorted output
                s.append('D');
                f(maze, i + 1, j, res, s,visited);
                s.deleteCharAt(s.length() - 1);

                s.append('L');
                f(maze, i, j - 1,  res, s,visited);
                s.deleteCharAt(s.length() - 1);

                s.append('R');
                f(maze, i, j + 1, res, s,visited);
                s.deleteCharAt(s.length() - 1);

                s.append('U');
                f(maze, i - 1, j,  res, s,visited);
                s.deleteCharAt(s.length() - 1);

                // Backtrack: unmark current cell
                visited[i][j] = false;
       
    }
}