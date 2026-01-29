package FileSystem;

abstract class Node {
    protected String name;
    protected Directory parent;

    public Node(String name, Directory parent) {
        this.name = name;
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public Directory getParent() {
        return parent;
    }

    public abstract long getSize();

    public abstract void delete();
}

