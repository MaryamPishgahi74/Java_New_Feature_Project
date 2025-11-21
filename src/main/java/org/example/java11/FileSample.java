package org.example.java11;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class FileSample {
    public static void main(String[] args) throws IOException {


        File f = new File("maryam.txt");
       // Files.writeString(f.toPath()," Hello Mary... :) ");
        String content = Files.readString(f.toPath());
        System.out.println(content);
    }
}
