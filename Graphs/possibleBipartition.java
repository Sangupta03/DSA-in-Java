package Graphs;

import java.util.*;
class possibleBipartition {
    public boolean possibleBipartitionQ(int n, int[][] dislikes) {
        
        int[] color=new int[n+1];
        Arrays.fill(color,-1);

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] dislike:dislikes){
            adj.get(dislike[0]).add(dislike[1]);
            adj.get(dislike[1]).add(dislike[0]);
        }

        for(int i=1;i<=n;i++){
            if(color[i]==-1){
                if(!dfs(i,0,adj,color)){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean dfs(int node,int colorNo,ArrayList<ArrayList<Integer>> adj,int[] color){

        color[node]=1-colorNo;

        for(int nbh:adj.get(node)){
            if(color[nbh]==-1){
                if(!dfs(nbh,1-colorNo,adj,color)){
                    return false;
                }
            }else{
                if(color[nbh]==color[node]){
                    return false;
                }
            }
        }
        return true;
    }
}
