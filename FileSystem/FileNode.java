package FileSystem;

class FileNode extends Node {
    private String content;

    public FileNode(String name, Directory parent, String content) {
        super(name, parent);
        this.content = content;
    }

    public String read() {
        return content;
    }

    @Override
    public long getSize() {
        return content.length();
    }

    @Override
    public void delete() {
        if (parent != null) {
            parent.removeChild(name);
        }
    }
}

