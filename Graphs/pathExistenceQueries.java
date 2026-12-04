package Graphs;
import java.util.*;
class pathExistenceQueries {
    public boolean[] pathExistenceQueriesQ(int n, int[] nums, int maxDiff, int[][] queries) {
        
        boolean[] ans=new boolean[queries.length];
        DisjointSet ds=new DisjointSet(n);

        //Connect adjacent nodes whose difference is within maxDiff
        for(int j=0;j<n-1;j++){
            if(nums[j+1]-nums[j]<=maxDiff){
                ds.unionBySize(j,j+1);
            }
        }

        int i=0;
        for(int[] querie:queries){
            ans[i++]=ds.findParent(querie[0])==ds.findParent(querie[1]);
        }
        
        return ans;
    }
}
class DisjointSet{
    ArrayList<Integer> parent=new ArrayList<>();
    ArrayList<Integer> size=new ArrayList<>();

    DisjointSet(int n){
        for(int i=0;i<n;i++){
            parent.add(i);
            size.add(1);
        }
    }

    public int findParent(int node){
        if(node==parent.get(node)){
            return node;
        }
        int ulp=findParent(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node);
    }

    public void unionBySize(int u,int v){
        int ulp_u=findParent(u);
        int ulp_v=findParent(v);

        if(ulp_v==ulp_u) return;

        if(size.get(u)<size.get(v)){
            parent.set(ulp_u,ulp_v);
            size.set(ulp_v,size.get(ulp_v)+size.get(ulp_u));
        }else{
            parent.set(ulp_v,ulp_u);
            size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
        }
    }
}