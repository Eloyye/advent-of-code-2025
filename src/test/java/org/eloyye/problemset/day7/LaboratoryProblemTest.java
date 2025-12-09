package org.eloyye.problemset.day7;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LaboratoryProblemTest {

    private LaboratoryProblem problem;
    private Stream<String> streamLines;

    @BeforeEach
    void setUp() throws IOException {
        final var ioLoader = new IODataLoader();
        streamLines = ioLoader.loadFromPath(Path.of("data/day7/example"));
        problem = new LaboratoryProblem();
    }

    @Test
    void numSplitsFromExample1() {
        var result = problem.numSplits(streamLines);
        var expected = 21;
        assertEquals(expected, result);
    }

    @Test
    void numDifferentTimelinesExample1() {
        final var result = problem.numDifferentTimelines(streamLines);
        final var expected = 40;
        assertEquals(expected, result);
    }
}