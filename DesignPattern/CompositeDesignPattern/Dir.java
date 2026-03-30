package DesignPattern.CompositeDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class Dir implements FileSystem {

    String name;
    List<FileSystem> fileSystemList;

    public Dir(String name) {
        this.name = name;
        fileSystemList = new ArrayList<>();
    }

    public void addFileSystem(FileSystem fileSystem) {
        fileSystemList.add(fileSystem);
    }

    @Override
    public void ls() {
        System.out.println("Dir Name : " + this.name);

        for(FileSystem fileSystem : fileSystemList) {
            fileSystem.ls();
        }
    }
}
