package Graphs;
import java.util.*;
class pathWithMaxProb {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {

        ArrayList<ArrayList<Pair>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            double prob=succProb[i];
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(new Pair(v,prob));
            adj.get(v).add(new Pair(u,prob));
        }

        double[] pb=new double[n];

        pb[start_node]=1.0;

        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Double.compare(b.prob,a.prob)); //maxHeap

        pq.offer(new Pair(start_node,1.0));

        while(!pq.isEmpty()){
            Pair p=pq.poll();
            int node=p.node;
            double prob=p.prob;

            if(node==end_node) return prob;
            if(prob<pb[node]) continue;

            for(Pair nbh:adj.get(node)){
                int adjNode=nbh.node;
                double wt=nbh.prob;

                double newProb=prob*wt;

                if(newProb>pb[adjNode]){
                    pb[adjNode]=newProb;
                    pq.offer(new Pair(adjNode,pb[adjNode]));
                }
            }
        }
        return 0.0;
    }
}
class Pair{
    int node;
    double prob;
    Pair(int node,double prob){
        this.node=node;
        this.prob=prob;
    }
}