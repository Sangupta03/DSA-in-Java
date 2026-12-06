package Graphs;
import java.util.*;
class Solution {
    public int openLock(String[] deadends, String target) {
        
        boolean[] vis=new boolean[10000+1];

        Queue<Pair> q=new LinkedList<>();
        HashSet<String> hs=new HashSet<>();

        
        for(String x: deadends){
            hs.add(x);
        }

        if (hs.contains("0000")) return -1;
        q.offer(new Pair("0000",0));
        vis[Integer.parseInt("0000")]=true;

        while(!q.isEmpty()){
            Pair p=q.poll();
            String code=p.code;
            int level=p.level;

            if(p.code.equals(target)) return level;

            for(int i=0;i<code.length();i++){
               
                char[] word=code.toCharArray();

                word[i]=(char)((code.charAt(i)-'0'+1)%10 + '0');
                //move forward
                String nWord=new String(word);
                if(!hs.contains(nWord) && !vis[Integer.parseInt(nWord)]){
                    q.offer(new Pair(nWord,level+1));
                    vis[Integer.parseInt(nWord)]=true;
                }

                //move backword
                word[i]=(char)((code.charAt(i)-'0'+9)%10 +'0');
                nWord=new String(word);

                if(!hs.contains(nWord) && !vis[Integer.parseInt(nWord)]){
                    q.offer(new Pair(nWord,level+1));
                    vis[Integer.parseInt(nWord)]=true;
                }
            }
        }
        return -1;
    }
}

class Pair{
    String code;
    int level;
    Pair(String code,int level){
        this.code=code;
        this.level=level;
    }
}