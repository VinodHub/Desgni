import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

interface FileSystem{
    void ls();
}
class File implements FileSystem{
    String name;
    public File(String name) {
        this.name = name;
    }
    @Override
    public void ls() {
        System.out.println("File name is : "+name);
    }
}
class Directory implements FileSystem{
    String name;
    List<FileSystem> fileSystemList;

    public Directory(String name, List<FileSystem> fileSystemList) {
        this.name = name;
        this.fileSystemList = fileSystemList;
    }

    @Override
    public void ls() {
        System.out.println("Directory  name is : "+name);

        for (FileSystem fileSystem: fileSystemList){
            fileSystem.ls();
        }
    }
}

public class CompositeMain {
    public static void main(String[] args) {
        List<FileSystem> fileSystemList = new ArrayList<>();
       for(int i=0;i<10;i++){
           File file = new File("File "+i);
           fileSystemList.add(file);
       }
       Directory directory = new Directory("dir",fileSystemList);
       directory.ls();
    }
}
