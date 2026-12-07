package Graphs;

import java.util.*;
class minHeightTrees {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        
        List<Integer> ans=new ArrayList<>();
        if(n==1) return Arrays.asList(0);

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int[] indegree=new int[n];

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            indegree[u]++;
            indegree[v]++;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<n;i++){
            if(indegree[i]==1){
                //leaf node
                q.offer(i);
            }
        }

        //do till n==2 or n==1, ans can be one or two roots
        while(n>2){
            int size=q.size(); //level by level , first the leaf nodes
            n-=size;

            for(int i=0;i<size;i++){
                int node=q.poll();

                for(int nbh:adj.get(node)){
                    indegree[nbh]--;
                    //remove edges and disconnect leaf nodes
                    if(indegree[nbh]==1){
                        q.offer(nbh);
                    }
                }
            }
        }

        while(!q.isEmpty()){
            ans.add(q.poll());
        }

        return ans;
    }
}


//brute force approach

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        
        List<Integer> ans=new ArrayList<>();
        if(n==1) return Arrays.asList(0);

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int minHeight=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            int height=findH(i,adj,n);

            if(height<minHeight){
                minHeight=height;
                ans.clear();
                ans.add(i);
            }else if(height==minHeight){
                ans.add(i);
            }
        }

        return ans;
    }

    public int findH(int node,ArrayList<ArrayList<Integer>> adj,int n){

        //plain bfs
        Queue<Integer> q=new LinkedList<>();
        boolean[] vis=new boolean[n];

        q.offer(node);
        vis[node]=true;

        int h=-1;// Root alone is at depth 0, so start at -1

        while(!q.isEmpty()){
            int size=q.size();
            //level by level to find height
            h++;
            for(int i=0;i<size;i++){
                int ele=q.poll();

                for(int nbh:adj.get(ele)){
                    if(!vis[nbh]){
                        q.offer(nbh);
                        vis[nbh]=true;
                    }
                }
            }
        }
        return h;
    }
}