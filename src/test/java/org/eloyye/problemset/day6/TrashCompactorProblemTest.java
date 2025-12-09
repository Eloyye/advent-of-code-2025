package org.eloyye.problemset.day6;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class TrashCompactorProblemTest {

    private IODataLoader loader;
    private TrashCompactorProblem problem;
    private Path path;

    @BeforeEach
    void setUp() {
        path = Path.of("data/day6/example");
        loader = new IODataLoader();
        problem = new TrashCompactorProblem();
    }

    @Test
    void calculateGrandTotalSum() {
        try {
            var result = problem.calculateGrandTotalSum(loader.loadFromPath(path));
            var expected = 4277556;
            assertEquals(expected, result);
        } catch (IOException e) {
            fail("Failed to load data from path: " + path);
        }
    }

    @Test
    void calculateGrandTotalSumColumnwise() {
        try {
            var result = problem.calculateGrandTotalSumColumnwise(loader.loadFromPath(path));
            var expected = 3263827;
            assertEquals(expected, result);
        } catch (IOException e) {
            fail("Failed to load data from path: " + path);
        }
    }
}