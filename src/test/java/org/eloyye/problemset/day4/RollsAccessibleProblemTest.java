package org.eloyye.problemset.day4;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class RollsAccessibleProblemTest {
    private RollsAccessibleProblem problem;

    @BeforeEach
    void setUp() {
        final Stream<String> streamLine;
        try {
            final var loader = new IODataLoader();
            streamLine = loader.loadFromPath(Path.of("data/day4/example"));
            this.problem = new RollsAccessibleProblem(streamLine);
        } catch (IOException e) {
            fail("Failed to load data from path: data/day4/example");
        }
    }

    @Test
    void firstExample() {
        final var expected = 13;
        final var actual = problem.rollsAccessible();
        assertEquals(expected, actual);
    }

    @Test
    void deletion() {
        final var expected = 43;
        final var actual = problem.removeAccessibleRollsUntilNoMoreAccessible();
        assertEquals(expected, actual);
    }

}