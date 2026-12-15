class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;

        List<int[]> res=new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                if(land[i][j]==1){
                    int r1=i;
                    int c1=j;
                    //find bottom-right column
                    int c2=j;
                    while(c2+1<n && land[i][c2+1]==1){
                        c2++;
                    }
                    //find bottom-right row
                    int r2=i;
                    while(r2+1<m && land[r2+1][j]==1){
                        r2++;
                    }
                    res.add(new int[]{r1,c1,r2,c2});

                    for(int row=r1;row<=r2;row++){
                        for(int col=c1;col<=c2;col++){
                            land[row][col]=0;
                        }
                    }

                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}