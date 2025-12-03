package org.eloyye.problemset.day3;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class EmergencyBankProblem2Test {
    @Test
    void calculateTotalOutputJoltage() {
        var problem = new EmergencyBankProblem2();
        var ioLoader = new IODataLoader();
        Stream<String> streamLine = null;
        try {
            streamLine = ioLoader.loadFromPath(Path.of("data/day3/example"));
            assertEquals(3121910778619L, problem.calculateTotalOutputJoltage(streamLine));
        } catch (IOException e) {
            fail("Failed to load data from path: data/day3/example");
        }
    }

}