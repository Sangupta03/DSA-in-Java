package Graphs;

import java.util.*;

class pacificAtlanticWater {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans=new ArrayList<>();

        int n=heights.length; 
        int m=heights[0].length;

        boolean[][] atlantic=new boolean[n][m];
        boolean[][] pacific=new boolean[n][m];

        //top row
        //bottom row
        for(int i=0;i<m;i++){
            dfs(0,i,pacific,heights,Integer.MIN_VALUE);
            dfs(n-1,i,atlantic,heights,Integer.MIN_VALUE);
        }

        for(int i=0;i<n;i++){
            dfs(i,0,pacific,heights,Integer.MIN_VALUE);
            dfs(i,m-1,atlantic,heights,Integer.MIN_VALUE);
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(atlantic[i][j] && pacific[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }

        return ans;
    }

    public void dfs(int i,int j,boolean[][] vis,int[][] heights,int prevVal){

        int n=vis.length;
        int m=vis[0].length;

        if(i<0 || i>=n || j<0 || j>=m || vis[i][j]) return;

        if(prevVal>heights[i][j]) return;

        vis[i][j]=true;

        int[] dr={-1,0,1,0};
        int[] dc={0,1,0,-1};

        for(int d=0;d<4;d++){
            int nrow=i+dr[d];
            int ncol=j+dc[d];
            dfs(nrow,ncol,vis,heights,heights[i][j]);
        }
    }
}