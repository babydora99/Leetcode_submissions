//Eulerian Path + Hierholzer’s Algorithm
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Deque<Integer>> graph=new HashMap<>();
        Map<Integer,Integer> degree=new HashMap<>();

        //build graph and calculate degree diff
        for(int[] pair:pairs){
            int u=pair[0];
            int v=pair[1];

            graph.computeIfAbsent(u,k->new ArrayDeque<>()).add(v);

            degree.put(u,degree.getOrDefault(u,0)+1);
            degree.put(v,degree.getOrDefault(v,0)-1);
        }
        //find starting vertex
        int start=pairs[0][0];

        for(int node:degree.keySet()){
            if(degree.get(node)==1){
                start=node;
                break;
            }
        }

        //find Eulerian path using DFS
        List<Integer> path=new ArrayList<>();
        dfs(start,graph,path);

        //reverse the path
        Collections.reverse(path);

        //convert vertices into pairs
        int[][] ans=new int[pairs.length][2];

        for(int i=0;i<pairs.length;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }

    private void dfs(int node,Map<Integer,Deque<Integer>> graph,List<Integer> path){
        Deque<Integer> edges=graph.get(node);

        while(edges!=null && !edges.isEmpty()){
            int next=edges.pollFirst();
            dfs(next,graph,path);
        }
        path.add(node);
    }
}