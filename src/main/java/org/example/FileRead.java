package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FileRead{
    Path path;
    BufferedReader reader;

    public FileRead(String filepath) {
        path = Path.of(filepath);
    }

    public Stream<String> fetchStream() throws IOException {
        return Files.lines(path);

    }


}
