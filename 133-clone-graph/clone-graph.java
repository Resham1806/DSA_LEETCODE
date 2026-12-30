class Solution {
    HashMap<Node,Node> map=new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node == null){
            return null;
        }

        if(map.containsKey(node)){
            return map.get(node);
        }
        Node clone=new Node(node.val);
        map.put(node,clone);

        for(int i=0;i<node.neighbors.size();i++){
            Node neighbors=node.neighbors.get(i);
            Node clonedngh=cloneGraph(neighbors);
            clone.neighbors.add(clonedngh);
        }

        return clone;
    }
}
