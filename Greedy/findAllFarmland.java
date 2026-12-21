package Greedy;
import java.util.*;
class findAllFarmland {
    public int[][] findFarmland(int[][] land) {
        
        int n=land.length;
        int m=land[0].length;
        ArrayList<int[]> res=new ArrayList<>();

        for(int r=0;r<n;r++){
            for(int c=0;c<m;c++){
                if(land[r][c]==1){

                    int r2=r;
                    while(r2+1<n && land[r2+1][c]==1){
                        r2++;
                    }

                    int c2=c;

                    while(c2+1<m && land[r][c2+1]==1){
                        c2++;
                    }

                    for(int i=r;i<=r2;i++){
                        for(int j=c;j<=c2;j++){
                            land[i][j]=0;
                        }
                    }
                    res.add(new int[]{r,c,r2,c2});
                }
            }
        }
        return res.toArray(new int[res.size()][4]);
    }
}