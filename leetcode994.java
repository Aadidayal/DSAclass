class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m= grid[0].length;
        int fresh=0;
        Queue<int[]> q= new LinkedList<>();
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.offer(new int []{i,j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0) return 0;

        int mins=0;
        while(!q.isEmpty()){
            int size= q.size();
            boolean change= false;
          
            for(int i=0; i<size;i++){
            int curr[]= q.poll();
            int r=curr[0];
            int c=curr[1];

            if(r-1>=0 && grid[r-1][c]==1){
                grid[r-1][c]=2;
                q.offer(new int []{r-1,c});
                fresh--;
                change=true;
            }
                 if (r + 1 < n && grid[r + 1][c] == 1) {
                    grid[r + 1][c] = 2;
                    q.offer(new int[]{r + 1, c});
                    fresh--;
                    change = true;
                }

                if (c - 1 >= 0 && grid[r][c - 1] == 1) {
                    grid[r][c - 1] = 2;
                    q.offer(new int[]{r, c - 1});
                    fresh--;
                    change = true;
                }

                if (c + 1 < m && grid[r][c + 1] == 1) {
                    grid[r][c + 1] = 2;
                    q.offer(new int[]{r, c + 1});
                    fresh--;
                    change = true;
                }
            }
            if(change) mins++;

        }
        if(fresh>0) return -1;
        return mins;
    }
}