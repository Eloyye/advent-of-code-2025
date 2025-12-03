package org.eloyye.network;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class IODataLoader {
    public Stream<String> loadFromPath(Path path) throws IOException {
        return Files.lines(path);
    }
}
