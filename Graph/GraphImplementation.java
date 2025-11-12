import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

class Pair {
    int first, second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class Pair2 {
    int first, second, tm;

    Pair2(int first, int second, int tm) {
        this.first = first;
        this.second = second;
        this.tm = tm;
    }
}

class Pair3 {
    int first, second, third;

    Pair3(int first, int second, int third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
}

class Graph {
    private Map<Integer, List<Integer>> adjList; // Adjacency List

    // Constructor
    public Graph() {
        adjList = new HashMap<>();
    }

    // Add a vertex
    public void addVertex(int v) {
        adjList.putIfAbsent(v, new ArrayList<>());
    }

    // Add an edge (u <-> v)
    public void addEdge(int u, int v, boolean isUndirected) {
        adjList.putIfAbsent(u, new ArrayList<>());
        adjList.putIfAbsent(v, new ArrayList<>());

        adjList.get(u).add(v); // Add edge u -> v

        if (isUndirected) {
            adjList.get(v).add(u);
        }
    }

    // Print the graph
    public void printGraph() {
        for (Map.Entry<Integer, List<Integer>> entry : adjList.entrySet()) {
            int vertex = entry.getKey();
            List<Integer> neighbours = entry.getValue();
            System.out.println(vertex + " -> " + neighbours);
        }
    }

    // Remove an edge
    public void removeEdge(int u, int v, boolean undirected) {
        if (adjList.containsKey(u))
            adjList.get(u).remove((Integer) v);
        if (undirected && adjList.containsKey(v))
            adjList.get(v).remove((Integer) u);
    }

    // Remove an vertex
    public void removeVertex(int v) {
        adjList.values().forEach(e -> e.remove((Integer) v));
        adjList.remove(v);
    }

    public ArrayList<Integer> bfsOfGraph(int v, ArrayList<ArrayList<Integer>> adj, int start) {
        ArrayList<Integer> bfs = new ArrayList<>();
        boolean[] vis = new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis[start] = true;

        while (!q.isEmpty()) {
            Integer node = q.poll();
            bfs.add(node);
            for (Integer it : adj.get(node)) {
                if (vis[it] == false) {
                    vis[it] = true;
                    q.add(it);
                }
            }
        }
        return bfs;
    }

    public static void dfs(int node, boolean vis[], ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> ls) {
        vis[node] = true;
        ls.add(node);
        for (Integer it : adj.get(node)) {
            if (vis[it] == false)
                dfs(it, vis, adj, ls);
        }
    }

    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis = new boolean[V];
        vis[1] = true;
        ArrayList<Integer> ls = new ArrayList<>();
        dfs(1, vis, adj, ls);

        return ls;
    }

    private static void dfs(int node, ArrayList<ArrayList<Integer>> adj, int[] vis) {
        vis[node] = 1;
        for (Integer it : adj.get(node)) {
            if (vis[it] == 0) {
                dfs(it, adj, vis);
            }
        }
    }

    public int NumberOfProvinces(ArrayList<ArrayList<Integer>> adj, int V) {
        int count = 0;
        int[] vis = new int[V + 1];

        for (int i = 1; i <= V; i++) {
            if (vis[i] == 0) {
                count++;
                dfs(i, adj, vis);
            }
        }

        return count;
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        int count = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                if (vis[row][col] == 0 && grid[row][col] == '1') {
                    count++;
                    bfs(row, col, vis, grid);
                }
            }
        }
        return count;
    }

    private void bfs(int ro, int co, int[][] vis, char[][] grid) {
        vis[ro][co] = 1;
        Queue<Pair> q = new LinkedList<Pair>();
        q.add(new Pair(ro, co));
        int n = grid.length;
        int m = grid[0].length;

        while (!q.isEmpty()) {
            int row = q.peek().first;
            int col = q.peek().second;
            q.remove();
            for (int delrow = -1; delrow <= 1; delrow++) {
                for (int delcol = -1; delcol <= 1; delcol++) {
                    int nrow = row + delrow;
                    int ncol = col + delcol;
                    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == '1'
                            && vis[nrow][ncol] == 0) {
                        vis[nrow][ncol] = 1;
                        q.add(new Pair(nrow, col));
                    }
                }
            }
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int iniColor = image[sr][sc];
        int[][] ans = image;
        int[] delrow = { -1, 0, +1, 0 };
        int[] delcol = { 0, +1, 0, -1 };

        dfs(sr, sc, ans, image, newColor, delrow, delcol, iniColor);
        return ans;
    }

    private void dfs(int row, int col, int[][] ans, int[][] image, int newColor, int[] delrow, int[] delcol, int iniColor) {
        ans[row][col] = newColor;
        int n = image.length;
        int m = image[0].length;
        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];
            if(nrow > 0 && nrow < n && ncol >= 0 && ncol < m && image[nrow][ncol] == iniColor && ans[nrow][ncol] != newColor) {
                dfs(nrow, ncol, ans, image, newColor, delrow, delcol, iniColor);
            }
        }
    }

    public int orangesRotten(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair2> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        int cntFresh = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j] == 2) {
                    q.add(new Pair2(i, j, 0));
                    vis[i][j] = 2;
                }
                else {
                    vis[i][j] = 0;
                }
                if(grid[i][j] == 1) cntFresh++;
            }
        }
        int tm = 0;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        int cnt = 0;

        while(!q.isEmpty()) {
            int r = q.peek().first;
            int c = q.peek().second;
            int t = q.peek().tm;
            tm = Math.max(tm, t);
            q.remove();

            for (int i = 0; i < 4; i++) {
                int nrow = r + drow[i];
                int ncol = c + dcol[i];

                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1) {
                    q.add(new Pair2(nrow, ncol, t + 1));
                    vis[nrow][ncol] = 2;
                    cnt++;
                }
            }
        }

        if(cnt != cntFresh) return -1;

        return tm;
    }

    public boolean isCycleBFS(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[V + 1];

        for (int i = 0; i <= V; i++) {
            vis[i] = 0;
        }

        vis[1] = 1;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(1, -1));

        while(!q.isEmpty()) {
            int node = q.peek().first;
            int parent = q.peek().second;
            q.poll();

            for(int it : adj.get(node)) {
                if(vis[it] == 0) {
                    vis[it] = 1;
                    q.add(new Pair(it, node));
                }
                else if(parent != it) return true;
            }
        }
        return false;
    }

    public boolean isCycleDFS(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[V + 1];

        for (int i = 1; i <= V; i++) {
            if(vis[i] == 0) {
                detectCycle(i, V, adj, vis);
            }
        }
        return false;
    }

    private boolean detectCycle(int node, int parent, ArrayList<ArrayList<Integer>> adj, int[] vis) {
        vis[node] = 1;

        for(int adjacentList : adj.get(node)) {
            if(vis[adjacentList] == 0) {
                if(detectCycle(adjacentList, node, adj, vis) == true) return true; 
            }
            else if(adjacentList != parent) return true;
        }
        return false;
    }

    public int[][] nearest(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        int dis[][] = new int[n][m];
        Queue<Pair3> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j] == 1) {
                    q.add(new Pair3(i, j, 0));
                    vis[i][j] = 1;
                }
                else vis[i][j] = 0;
            }
        }
        int[] delrow = {-1,0,+1,0};
        int[] delcol = {0,+1,0,-1};

        while(!q.isEmpty()) {
            int row = q.peek().first;
            int col = q.peek().second;
            int steps = q.peek().third;
            q.remove();
            dis[row][col] = steps;
            for (int i = 0; i < 4; i++) {
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];
                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0) {
                    vis[nrow][ncol] = 1;
                    q.add(new Pair3(nrow, ncol, steps + 1));
                }
            }
        }
        return dis;
    }

    public static void dfs(int row, int col, int[][] vis, char[][] mat, int[] delrow, int[] delcol) {
        vis[row][col] = 1;
        int n = mat.length;
        int m = mat[0].length;
        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && mat[nrow][ncol] == 'O') {
                dfs(nrow, ncol, vis, mat, delrow, delcol);
            }
        }
    }

    static char[][] fill(int n, int m, char[][] mat) {
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        int[][] vis = new int[n][m];

        // Traverse 1st and last row
        for (int j = 0; j < m; j++) {
            // 1st row
            if(vis[0][j] == 0 && mat[0][j] == 'O') {
                dfs(0, j, vis, mat, delrow, delcol);
            }
            // last row
            if(vis[n-1][j] == 0 && mat[n-1][j] == 'O') {
                dfs(n-1, j, vis, mat, delrow, delcol);
            }
        }

        for (int i = 0; i < n; i++) {
             // 1st col
            if(vis[i][0] == 0 && mat[i][0] == 'O') {
                dfs(i, 0, vis, mat, delrow, delcol);
            }
            // last col
            if(vis[i][m-1] == 0 && mat[i][m-1] == 'O') {
                dfs(i, m-1, vis, mat, delrow, delcol);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(vis[i][j] == 0 && mat[i][j] == 'O') {
                    mat[i][j] = 'X';
                }
            }
        }
        
        return mat;
    }

    public int noOfEnclaves(int[][] grid) {
        Queue<Pair> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(i == 0 || j == 0 || i == n - 1 || j == m - 1) {
                    if(grid[i][j] == 1) {
                        q.add(new Pair(i, j));
                        vis[i][j] = 1;
                    }
                }
            }
        }
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()) {
            int row = q.peek().first;
            int col = q.peek().second;
            q.remove();

            for (int i = 0; i < 4; i++) {
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];

                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1) {
                    q.add(new Pair(nrow, ncol));
                    vis[nrow][ncol] = 1;
                }
            }
        }
    
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && vis[i][j] == 0) count++;
            }
        }
        return count;
    }

    private void dfs(int row, int col, int[][] vis, int[][] grid, ArrayList<String> vec, int row0, int col0) {
        vis[row][col] = 1;
        vec.add(toString(row - row0, col - col0));
        int n = grid.length;
        int m = grid[0].length;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,-1,0,1};
        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1) {
                dfs(nrow, ncol, vis, grid, vec, row0, col0);
            }
        }
    }

    public int countDistinctIslands(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        HashSet<ArrayList<String>> st = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(vis[i][j] == 0 && grid[i][j] == 1) {
                    ArrayList<String> vec = new ArrayList<>();
                    dfs(i, j, vis, grid, vec, i, j);
                    st.add(vec);
                }
            }
        }
        return st.size();
    }

    private String toString(int r, int c) {
        return Integer.toString(r) + "" + Integer.toString(c);
    }

    private boolean check(int start, int V, ArrayList<ArrayList<Integer>> adj, int[] color) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] = 0;

        while(!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            for(int it : adj.get(node)) {
                if(color[it] == -1) {
                    color[it] = 1 - color[node];
                    q.add(it);
                }
                else if(color[it] == color[node]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] color = new int[V];
        for (int i = 0; i < V; i++) {
            color[i] = -1;
        }
        for (int i = 0; i < V; i++) {
            if(color[i] == -1) {
                if(check(i, V, adj, color) == false) return false;
            }
        }
        return true;
    }

    public boolean isBipartiteUsingDFS(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] color = new int[V];
        for (int i = 0; i < V; i++) {
            color[i] = -1;
        }
        for (int i = 0; i < V; i++) {
            if(color[i] == -1) {
                if(dfs(i, 0, color, adj) == false) return false;
            }
        }
        return true;
    }

    public boolean dfs(int node, int col, int color[], ArrayList<ArrayList<Integer>> adj) {
        color[node] = col;
        for(int it : adj.get(node)) {
            if(color[it] == -1) {
                if(dfs(node, 1 - col, color, adj) == false) return false;
            }
            else if(color[it] == col) return false;
        }
        return true;
    }
}

public class GraphImplementation {
    public static void main(String[] args) {
        // Graph graph = new Graph();

        // Adding vertices
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addVertex(3);
        // graph.addVertex(4);

        // // Adding edges (true = undirected)
        // graph.addEdge(1, 2, true);
        // graph.addEdge(1, 3, true);
        // graph.addEdge(2, 4, true);
        // graph.addEdge(3, 4, true);

        // Print the graph
        // graph.printGraph();
        // System.out.println("\n\n");
        // graph.removeEdge(1, 2, true);
        // graph.removeVertex(1);
        // graph.printGraph();

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            arr.add(new ArrayList<>());
        }

        arr.get(1).add(2);
        arr.get(1).add(6);

        arr.get(2).add(1);
        arr.get(2).add(3);
        arr.get(2).add(4);

        arr.get(3).add(2);

        arr.get(4).add(2);
        arr.get(4).add(5);

        arr.get(5).add(4);
        arr.get(5).add(8);

        arr.get(6).add(4);
        arr.get(6).add(9);
        arr.get(6).add(1);

        // System.out.println(arr.get(1));

        // System.out.println(graph.bfsOfGraph(10, arr, 1));

        int[] a = new int[10];
        int[] b = a;

        System.out.println(a);
        System.out.println(b);
    }
}