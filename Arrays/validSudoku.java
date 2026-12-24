import java.util.*;
//m1
class validSudoku {
    public boolean isValidSudoku(char[][] board) {
        
        //validate rows

        for(int i=0;i<9;i++){ //row
            HashSet<Character> hs=new HashSet<>();
            for(int j=0;j<9;j++){ //col
                if(board[i][j]=='.') continue;

                if(hs.contains(board[i][j])){
                    return false;
                }
                hs.add(board[i][j]);
            }
        }

        //validate cols

        for(int col=0;col<9;col++){
            HashSet<Character> hs=new HashSet<>();
            for(int row=0;row<9;row++){
                if(board[row][col]=='.') continue;

                if(hs.contains(board[row][col])){
                    return false;
                }
                hs.add(board[row][col]);
            }
        }

        //validate each box

        for(int sr=0;sr<9;sr+=3){
            int er=sr+2;  //sr-start row //er-end row
            for(int sc=0;sc<9;sc+=3){
                int ec=sc+2;

                if(!isValid(board,sr,sc,er,ec)) return false;

            }
        }
        return true;
    }

    public boolean isValid(char[][] board,int sr,int sc,int er,int ec){
        HashSet<Character> hs=new HashSet<>();

        for(int i=sr;i<=er;i++){
            for(int j=sc;j<=ec;j++){

                if(board[i][j]=='.') continue;
                if(hs.contains(board[i][j])){
                    return false;
                }
                hs.add(board[i][j]);
            }
        }
        return true;
    }
}


//approach 2

class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> hs = new HashSet<>();
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char c = board[row][col];
                if (c == '.') continue;

                String rKey = c + " in row " + row;
                String cKey = c + " in col " + col;
                String bKey = c + " in box " + (row / 3) + (col / 3);

                if (hs.contains(rKey) || hs.contains(cKey) || hs.contains(bKey)) {
                    return false;
                }
                hs.add(rKey);
                hs.add(cKey);
                hs.add(bKey);
            }
        }
        return true;
    }
}