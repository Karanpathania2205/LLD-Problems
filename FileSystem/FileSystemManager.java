package FileSystem;

import java.util.concurrent.locks.*;

class FileSystemManager {
    private static FileSystemManager instance;

    private final Directory root;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    private FileSystemManager() {
        root = new Directory("/", null);
    }

    public static FileSystemManager getInstance() {
        if (instance == null) {
            synchronized (FileSystemManager.class) {
                if (instance == null) {
                    instance = new FileSystemManager();
                }
            }
        }
        return instance;
    }

    /* ================== PUBLIC APIs ================== */

    public void mkdir(String path) {
        lock.writeLock().lock();
        try {
            Directory parent = traverseToParent(path);
            String dirName = getLastPart(path);
            parent.addChild(new Directory(dirName, parent));
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void addFile(String path, String content) {
        lock.writeLock().lock();
        try {
            Directory parent = traverseToParent(path);
            String fileName = getLastPart(path);
            parent.addChild(new FileNode(fileName, parent, content));
        } finally {
            lock.writeLock().unlock();
        }
    }

    public String readFile(String path) {
        lock.readLock().lock();
        try {
            Node node = traverse(path);
            if (!(node instanceof FileNode)) {
                throw new RuntimeException("Not a file");
            }
            return ((FileNode) node).read();
        } finally {
            lock.readLock().unlock();
        }
    }

    public long getSize(String path) {
        lock.readLock().lock();
        try {
            return traverse(path).getSize();
        } finally {
            lock.readLock().unlock();
        }
    }

    public void delete(String path) {
        lock.writeLock().lock();
        try {
            traverse(path).delete();
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void ls(String path) {
        lock.readLock().lock();
        try {
            Node node = traverse(path);
            if (!(node instanceof Directory)) {
                throw new RuntimeException("Not a directory");
            }
            for (Node child : ((Directory) node).listChildren()) {
                System.out.println(child.getName());
            }
        } finally {
            lock.readLock().unlock();
        }
    }

    /* ================== HELPERS ================== */

    private Node traverse(String path) {
        if (path.equals("/")) return root;

        String[] parts = path.split("/");
        Node curr = root;

        for (String part : parts) {
            if (part.isEmpty()) continue;
            if (!(curr instanceof Directory)) {
                throw new RuntimeException("Invalid path");
            }
            curr = ((Directory) curr).getChild(part);
            if (curr == null) {
                throw new RuntimeException("Path not found");
            }
        }
        return curr;
    }

    private Directory traverseToParent(String path) {
        int lastSlash = path.lastIndexOf('/');
        String parentPath = (lastSlash == 0) ? "/" : path.substring(0, lastSlash);
        Node parent = traverse(parentPath);
        if (!(parent instanceof Directory)) {
            throw new RuntimeException("Invalid parent directory");
        }
        return (Directory) parent;
    }

    private String getLastPart(String path) {
        return path.substring(path.lastIndexOf('/') + 1);
    }
}

