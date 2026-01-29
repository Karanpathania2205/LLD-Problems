package FileSystem;

import java.util.*;

class Directory extends Node {
    private Map<String, Node> children = new HashMap<>();

    public Directory(String name, Directory parent) {
        super(name, parent);
    }

    public void addChild(Node node) {
        children.put(node.getName(), node);
    }

    public Node getChild(String name) {
        return children.get(name);
    }

    public void removeChild(String name) {
        children.remove(name);
    }

    public Collection<Node> listChildren() {
        return children.values();
    }

    @Override
    public long getSize() {
        long size = 0;
        for (Node child : children.values()) {
            size += child.getSize();
        }
        return size;
    }

    @Override
    public void delete() {
        for (Node child : new ArrayList<>(children.values())) {
            child.delete();
        }
        if (parent != null) {
            parent.removeChild(name);
        }
    }
}

