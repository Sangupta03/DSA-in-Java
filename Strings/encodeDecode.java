import java.util.*;
class encodeDecode{

    public String encode(String arr[]) {
        // write your logic to encode the strings
        StringBuilder sb=new StringBuilder();
      
        for(int i=0;i<arr.length;i++){
            sb.append(arr[i].length());
            sb.append("/:");
            sb.append(arr[i]);
        }
        return sb.toString();
    }

    public ArrayList<String> decode(String s) {
        // write your logic to decode the string
        ArrayList<String> ls=new ArrayList<>();
        
        int i=0;
        
        while(i<s.length()){
            
            int j=s.indexOf("/:",i);
            int len=Integer.parseInt(s.substring(i,j));
            
            int start=j+2;
            ls.add(s.substring(start,start+len));
            i=start+len;
        }
        
        return ls;
    }
}