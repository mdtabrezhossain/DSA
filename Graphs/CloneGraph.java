class CloneGraph {
    HashMap<Node, Node> visited;

    Node cloneGraph(Node node) {
        if (node == null)
            return null;

        visited = new HashMap<>();

        return helper(node);
    }

    Node helper(Node node) {
        if (visited.containsKey(node))
            return visited.get(node);

        Node clone = new Node(node.val);
        visited.put(node, clone);

        for (Node neighbor : node.neighbors)
            clone.neighbors.add(helper(neighbor));

        return clone;
    }

    Node cloneGraph(Node node) {
        if (node == null)
            return null;

        Queue<Node> queue = new LinkedList<>();
        HashMap<Node, Node> visited = new HashMap<>();

        queue.add(node);
        visited.put(node, new Node(node.val));

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            Node clone = visited.get(current);

            for (Node neighbor : current.neighbors) {
                Node neighborClone;

                if (!visited.containsKey(neighbor)) {
                    queue.add(neighbor);
                    neighborClone = new Node(neighbor.val);
                    visited.put(neighbor, neighborClone);
                } else {
                    neighborClone = visited.get(neighbor);
                }

                clone.neighbors.add(neighborClone);
            }
        }

        return visited.get(node);
    }
}