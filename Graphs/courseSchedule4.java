package Graphs;
import java.util.*;

class courseSchedule4 {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int n=numCourses;
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] pre:prerequisites){
            adj.get(pre[0]).add(pre[1]);
        }
        boolean[][] isReach=new boolean[n][n];

        for(int i=0;i<n;i++){
            boolean[] vis=new boolean[n];

            dfs(i,vis,adj,isReach[i]);
        }
        List<Boolean> ans=new ArrayList<>();

        for(int[] q:queries){
            ans.add(isReach[q[0]][q[1]]);
        }
        return ans;
    }

    public void dfs(int node,boolean[] vis,ArrayList<ArrayList<Integer>> adj,boolean[] reach){

        vis[node]=true;

        for(int nbh:adj.get(node)){
            if(!vis[nbh]){
                reach[nbh]=true;
                dfs(nbh,vis,adj,reach);
            }
        }

    }
}

//using topological sorting

class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int n=numCourses;
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree=new int[n];
        for(int[] pre:prerequisites){
            adj.get(pre[0]).add(pre[1]);
            indegree[pre[1]]++;
        }
        
        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }

        boolean[][] pre=new boolean[n][n];

        //node is a prerequisite of nbh, Every prerequisite of node is also a prerequisite of nbh
        while(!q.isEmpty()){
            int node=q.poll();

            for(int nbh:adj.get(node)){
                pre[nbh][node]=true;

                for(int i=0;i<n;i++){
                    if(pre[node][i]==true){
                        pre[nbh][i]=true;
                    }
                }

                indegree[nbh]--;
                if(indegree[nbh]==0){
                    q.offer(nbh);
                }
            }
        }

        List<Boolean> ans=new ArrayList<>();

        for(int[] x:queries){
           ans.add(pre[x[1]][x[0]]);
        }
        return ans;
    }
}