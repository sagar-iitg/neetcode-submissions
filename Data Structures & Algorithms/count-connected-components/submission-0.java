class Solution {
    public int countComponents(int n, int[][] edges) {
        //n -- no of vertices/node
        
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(visited[i]==false){
                dfs(visited,adj,i);
                count++;
            }
        }
        return count;
    }
    static void dfs(boolean[] visited, List<List<Integer>> adj,int srcNode){
        visited[srcNode]=true;
        for(int neig:adj.get(srcNode)){
            if(visited[neig]==false){
                dfs(visited,adj,neig);
            }
        }
    }
}
