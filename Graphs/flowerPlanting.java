package Graphs;
import java.util.*;

//bipartite graph coloring
class flowerPlanting {
    public int[] gardenNoAdj(int n, int[][] paths) {
        
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] path:paths){
            adj.get(path[0]).add(path[1]);
            adj.get(path[1]).add(path[0]);
        }

        int[] colors=new int[n];  //each color value, can be 0,1,2,3,4
        //0 mean unvisited

        for(int i=1;i<=n;i++){
            if(colors[i-1]==0){ //1 based indexing to 0 based indexing
               dfs(i,colors,adj);
            }
        }
        return colors;
    }

    public void dfs(int node,int[] color,ArrayList<ArrayList<Integer>> adj){

        // Track which of the 4 colors are already taken by adjacent gardens
        boolean[] used=new boolean[5]; //0,1,2,3,4 color used

        for(int nbh:adj.get(node)){
            if(color[nbh-1]!=0){
                used[color[nbh-1]]=true;
            }
        }

        for(int i=1;i<=4;i++){
            if(!used[i]){
                color[node-1]=i;
            }
        }

        //remaining unvisited neighbors are colored next

        for(int nbh:adj.get(node)){
            if(color[nbh-1]==0){
                dfs(nbh,color,adj);
            }
        }
    }
}