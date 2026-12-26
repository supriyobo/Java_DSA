class Solution {
    public static void l1(int Node,ArrayList<ArrayList<Integer>>adjls,int vis[]){
    vis[Node]=1;
    for(Integer It : adjls.get(Node)){
        if(vis[It]==0){
          l1(It,adjls,vis);

        }
        }
    }
    public int findCircleNum(int[][] isConnected) {
           int V = isConnected.length;
        ArrayList<ArrayList<Integer>>adjls=new ArrayList<>();
        for(int i=0;i<V;i++){
        adjls.add(new ArrayList<Integer>());
        }
        for(int i=0;i<V;i++){
            for(int j=0;j<V;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adjls.get(i).add(j);
                    adjls.get(j).add(i);

                }
            }
        }
        int vis[]=new int[V];
        int cnt=0;
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                cnt++;
                l1(i,adjls,vis);
            }
        }
        return cnt;
    }
}