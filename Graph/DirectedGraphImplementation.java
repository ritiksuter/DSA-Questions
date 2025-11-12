import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

class Pair {
    int first, second;
    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class DirectedGraph {
    public boolean dfsCheck(int node, ArrayList<ArrayList<Integer>> adj, int[] vis, int[] pathVis) {
        vis[node] = 1;
        pathVis[node] = 1;

        for(int it : adj.get(node)) {
            if(vis[it] == 0) {
                if(dfsCheck(it, adj, vis, pathVis) == true) return true;
            }
            else if(vis[it] == 1 && pathVis[it] == 1) return true;
        }
        pathVis[node] = 0;
        return false;
    }

    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[V];
        int[] pathVis = new int[V];

        for (int i = 0; i < V; i++) {
            if(vis[i] == 0) {
                if(dfsCheck(i, adj, vis, pathVis) == true) return true;
            }
        }
        return false;
    }

    public List<Integer> eventualSafeNodes(int V, List<List<Integer>> adj) {
        int[] vis = new int[V];
        int[] pathVis = new int[V];
        int[] check = new int[V];
        for (int i = 0; i <= V; i++) {
            if(vis[i] == 0) {
                dfsSafeNodes(i, adj, vis, pathVis, check);
            }
        }
        List<Integer> safeNodes = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if(check[i] == 1) safeNodes.add(i);
        }
        return safeNodes;
    }

    private boolean dfsSafeNodes(int node, List<List<Integer>> adj, int[] vis, int[] pathVis, int[] check) {
        vis[node] = 1;
        pathVis[node] = 1;
        check[node] = 0;
        for(int it : adj.get(node)) {
            if(vis[it] == 0) {
                if(dfsSafeNodes(it, adj, vis, pathVis, check) == true) {
                    check[node] = 0;
                    return true;
                }
            }
            else if(pathVis[it] == 1) {
                check[node] = 0;
                return true;
            }
        }
        check[node] = 1;
        pathVis[node] = 0;
        return false;
    }

    public int[] toposort(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[V];
        Stack<Integer> st = new Stack<>();
        
        for (int i = 0; i < V; i++) {
            if(vis[i] == 0) {
                toposortDFS(i, V, adj, vis, st);
            }
        }
        int[] ans = new int[V];
        int i = 0;

        while(!st.isEmpty()) {
            ans[i++] = st.peek();
            st.pop();
        }
        return ans;
    }

    private void toposortDFS(int node, int V, ArrayList<ArrayList<Integer>> adj, int[] vis, Stack<Integer> st) {
        vis[node] = 1;

        for(int it : adj.get(node)) {
            if(vis[it] == 0) {
                toposortDFS(it, V, adj, vis, st);
            }
        }
        st.push(node);
    }

    public int[] toposortBFS(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] indegree = new int[V];
        for (int i = 0; i < V; i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if(indegree[i] == 0) q.add(i);
        }
        int[] topo = new int[V];
        int i = 0;
        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            topo[i++] = node;
            for(int it : adj.get(node)) {
                indegree[it]--;
                if(indegree[it] == 0) {
                    q.add(it);
                }
            }
        }
        return topo;
    }

    public boolean detectCycle(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] inorder = new int[V];

        for (int i = 0; i < V; i++) {
            for(int it : adj.get(i)) {
                inorder[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if(inorder[i] == 0) {
                q.add(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            count++;
            for(int it : adj.get(node)) {
                inorder[it]--;
                if(inorder[it] == 0) {
                    q.add(it);
                }
            }
        }
        if(count == V) return false;
        return true;
    }

    public boolean isPossible(int V, int[][] prerequites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        int m = prerequites.length;
        for (int i = 0; i < m; i++) {
            adj.get(prerequites[i][0]).add(prerequites[i][1]);
        }
        int[] indegree = new int[V];
        for (int i = 0; i < V; i++) {
            for(int it : adj.get(i)) {
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if(indegree[i] == 0) q.add(i);
        }
        List<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            topo.add(node);
            for(int it : adj.get(node)) {
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        if(topo.size() == V) return true;
        return false;
    }

    public List<Integer> getSafeNodes(int V, ArrayList<ArrayList<Integer>> adj) {
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        int[] inorder = new int[V];

        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for(int it : adj.get(i)) {
                revAdj.get(it).add(i);
                inorder[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if(inorder[i] == 0) q.add(i);
        }

        List<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            ans.add(node);

            for(int it : revAdj.get(node)) {
                inorder[it]--;
                if(inorder[it] == 0) q.add(it);
            }
        }
        Collections.sort(ans);
        return ans;
    }

    public String findOrder(String[] dict, int N, int K) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < N - 1; i++) {
            String s1 = dict[i];
            String s2 = dict[i + 1];
            int len = Math.min(s1.length(), s2.length());
            for (int ptr = 0; ptr < len; ptr++) {
                if(s1.charAt(ptr) != s2.charAt(ptr)) {
                    adj.get(s1.charAt(ptr) - 'a').add(s2.charAt(ptr) - 'a');
                    break;
                }
            }
        }
        int[] topo = toposort(K, adj);
        String ans = "";
        for (int i = 0; i < topo.length; i++) {
            ans = ans + (char) (topo[i] + (int) ('a'));
        }
        return ans;
    }

    public void toposort(int node, ArrayList<ArrayList<Pair>> adj, int[] vis, Stack<Integer> st) {
        vis[node] = 1;
        for (int i = 0; i < adj.get(node).size(); i++) {
            int V = adj.get(node).get(i).first;
            if(vis[V] == 0) {
                toposort(V, adj, vis, st);
            }
        }
        st.add(node);
    }

    public int[] shortestPath(int N, int M, int[][] edges) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            ArrayList<Pair> temp = new ArrayList<>();
            adj.add(temp);
        }
        for (int i = 0; i < M; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            adj.get(u).add(new Pair(v, wt));
        }
        int[] vis = new int[N];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < N; i++) {
            if(vis[i] == 0) toposort(i, adj, vis, st);
        }
        int[] dist = new int[N];
        for (int i = 0; i < N; i++) {
            dist[i] = (int) (1e9);
        }
        dist[0] = 0;

        while(!st.isEmpty()) {
            int node = st.peek();
            st.pop();
            for (int i = 0; i < adj.get(node).size(); i++) {
                int V = adj.get(node).get(i).first;
                int wt = adj.get(node).get(i).second;
                if(dist[node] + wt < dist[V]) {
                    dist[V] = wt + dist[node];
                }
            }
        }
        return dist;
    }
}

public class DirectedGraphImplementation {
    public static void main(String[] args) {
        
    }
}