class DisjointSet{
    int[] parent, rank;
    DisjointSet(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i<n; i++) parent[i] = i;
    }
    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y){
        int rootX = find(x), rootY = find(y);
        if(rootX == rootY) return ;
        if(rank[rootX] < rank[rootY]){
            parent[rootX] = rootY;
        }else if(rank[rootX] > rank[rootY]){
            parent[rootY] = rootX;
        }else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DisjointSet ds = new DisjointSet(n);
        for(List<Integer> pair: pairs){
            ds.union(pair.get(0), pair.get(1));
        }
        Map<Integer, List<Integer>> grps = new HashMap<>();
        for(int i = 0; i<n; i++){
            int root = ds.find(i);
            grps.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] res = new char[n];
        for(List<Integer> grp: grps.values()){
            List<Character> chars = new ArrayList<>();
            for(int idx: grp){
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);
            // Collections.sort(grp);
            for(int i = 0; i<grp.size(); i++){
                res[grp.get(i)] = chars.get(i);
            }
        }
        return new String(res);
    }
}