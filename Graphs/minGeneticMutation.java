package Graphs;
import java.util.*;

class minGeneticMutation {
    public int minMutation(String startGene, String endGene, String[] bank) {
        
        HashSet<String> hs=new HashSet<>();

        for(String x:bank){
            hs.add(x);
        }
        if(startGene==endGene) return 0;

        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(startGene,0));
        char[] genes={'A','C','G','T'};


        while(!q.isEmpty()){
            Pair p=q.poll();
            int level=p.level;
            String gene=p.gene;

            if(gene.equals(endGene)) return level;

            for(int i=0;i<gene.length();i++){
                for(char ch:genes){

                    char[] word=gene.toCharArray();
                    word[i]=ch;

                    String nWord=new String(word);

                    if(hs.contains(nWord)){
                        q.offer(new Pair(nWord,level+1));
                        hs.remove(nWord);
                    }
                }
            }
        }
        return -1;
    }
}

class Pair{
    int level;
    String gene;
    Pair(String gene,int level){
        this.gene=gene;
        this.level=level;
    }
}