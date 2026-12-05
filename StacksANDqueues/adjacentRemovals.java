package StacksANDqueues;
import java.util.*;
class adjacentRemovals {
    public String resultingString(String s) {
        
        Deque<Integer> stk=new ArrayDeque<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(!stk.isEmpty() && Math.abs(s.charAt(stk.peek())-ch)==1){
                stk.pop();
            }else if((!stk.isEmpty() && s.charAt(stk.peek())=='a' && ch=='z') || (!stk.isEmpty() && s.charAt(stk.peek())=='z' && ch=='a')){
                stk.pop();
            }else{
                stk.push(i);
            }
        }

        StringBuilder sb=new StringBuilder();
        while(!stk.isEmpty()){
           
            sb.append(s.charAt(stk.pop()));
        }

        return sb.reverse().toString();
    }
}