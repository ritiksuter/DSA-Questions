package Java.Recursion.Practice_Questions;

public class WordSearch {
    public static void main(String[] args) {
        char[][] board = {{'A','B','C','E'}, {'S','F','C','S'}, {'A','D','E','E'}};
        String word = "ABCCED";
        System.out.println(exist(board, word));
    }
    public static boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                visited[i][j] = true;
                if(board[i][j] == word.charAt(0) && func(0, i, j, board, word, visited)) {
                    return true;
                }
                visited[i][j] = false;
            }
        }
        return false;
    }
    public static boolean func(int curr, int i, int j, char[][] board, String word, boolean[][] visited) {
        if(curr == word.length()-1) return true;

        if(i-1 >= 0 && board[i-1][j] == word.charAt(curr+1) && !visited[i-1][j]) {
            visited[i-1][j] = true;
            boolean ans = func(curr+1, i-1, j, board, word, visited);
            if(ans) return true;
            visited[i-1][j] = false;
        }
        if(j-1 >= 0 && board[i][j-1] == word.charAt(curr+1) && !visited[i][j-1]) {
            visited[i][j-1] = true;
            boolean ans = func(curr+1, i, j-1, board, word, visited);
            if(ans) return true;
            visited[i][j-1] = false;
        }
        if(i+1 < board.length && board[i+1][j] == word.charAt(curr+1) && !visited[i+1][j]) {
            visited[i+1][j] = true;
            boolean ans = func(curr+1, i+1, j, board, word, visited);
            if(ans) return true;
            visited[i+1][j] = false;
        }
        if(j+1 < board[0].length && board[i][j+1] == word.charAt(curr+1) && !visited[i][j+1]) {
            visited[i][j+1] = true;
            boolean ans = func(curr+1, i, j+1, board, word, visited);
            if(ans) return true;
            visited[i][j+1] = false;
        }

        return false;
    }
}