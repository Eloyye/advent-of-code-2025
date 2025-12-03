package org.eloyye.problemset.day3;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class EmergencyBankTest {
    @Test
    void SingleTest() {
        var loader = new IODataLoader();
        try {
            var streamLine = loader.loadFromPath(Path.of("data/day3/example"));
            var problem = new EmergencyBankProblem();
            assertEquals(357, problem.calculateTotalOutputJoltage(streamLine));
        } catch (IOException e) {
            fail("Failed to load data from path: data/day3/example");
        }
    }
}
