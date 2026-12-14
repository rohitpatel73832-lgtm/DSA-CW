class Solution {
    public class Pair{
        int row;
        int col;

        Pair(int row, int col){
            this.row=row;
            this.col=col;
        }
    }
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

       // boolean[][] vis= new boolean[m][n];
        Queue<Pair> q= new LinkedList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j));
                    //vis[i][j]=true;
                }
            }
        }

        int count=0;
        while(q.size()>0){

            int  s=q.size();

            while(s-->0){
            Pair front= q.remove();

            int r=front.row;
            int c=front.col;

            //upper
            if(r>0 && grid[r-1][c]==1 ){
                q.add(new Pair(r-1,c));
                //vis[r-1][c]=true;
                grid[r-1][c]=2;
            }

            //lower
            if(r<m-1 && grid[r+1][c]==1 ){
                q.add(new Pair(r+1,c));
                //vis[r+1][c]=true;
                grid[r+1][c]=2;
            }

            //left
            if(c>0 && grid[r][c-1]==1 ){
                q.add(new Pair(r,c-1));
                //vis[r][c-1]=true;
                grid[r][c-1]=2;
            }

            //right
            if(c<n-1 && grid[r][c+1]==1){
                q.add(new Pair(r,c+1));
                //vis[r][c+1]=true;
                grid[r][c+1]=2;
            }

            }
            

            if (q.size() > 0) {
                count++;
            }
        }
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return count;
    }
}