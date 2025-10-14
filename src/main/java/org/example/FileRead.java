package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileRead{
    Path path;

    public FileRead(String filepath) {
        path = Path.of(filepath);
    }

    public Stream<String> fetchStream() throws IOException {
        return Files.lines(path);
    }


    public List<String> fetchStrings() throws IOException {

        try(BufferedReader reader = Files.newBufferedReader(path)){
            return reader.lines().toList();
        }


    }


}
