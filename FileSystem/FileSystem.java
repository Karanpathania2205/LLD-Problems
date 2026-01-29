package FileSystem;

public class FileSystem {
    public static void main(String[] args) {
        FileSystemManager fs = FileSystemManager.getInstance();

        fs.mkdir("/docs");
        fs.mkdir("/docs/java");
        fs.addFile("/docs/java/readme.txt", "Java File System");

        fs.ls("/docs");
        System.out.println("Size: " + fs.getSize("/docs"));
        System.out.println("Read: " + fs.readFile("/docs/java/readme.txt"));

        fs.delete("/docs");
    }
}
