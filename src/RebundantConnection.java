public class RebundantConnection {
    static class DSU{
        int[] parent;
        
        DSU() {
            parent = new int[1000];
            for(int i=0;i<1000;i++){
                parent[i]=i;
            }
        }

    int find(int x){
        if(parent[x]!=x) {
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    boolean union(int x, int y){
        int px=find(x);
        int py=find(y); 
        if(px==py) return false;
        parent[x]=py;
        return true;
    }
}
    public static int[] main(int[][] edges) {
        int n=edges.length;
        DSU dsu=new DSU();
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            if(!dsu.union(u,v)){
                return edge;
            }
        }
        return new int[]{};
    }
}
