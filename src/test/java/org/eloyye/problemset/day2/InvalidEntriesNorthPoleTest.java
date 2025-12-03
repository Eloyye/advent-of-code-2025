package org.eloyye.problemset.day2;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class InvalidEntriesNorthPoleTest {
    private InvalidEntriesNorthPole problem;
    private IODataLoader loader;


    @Test
    void InvalidIds() {
        var path = Path.of("data/day2/dataset.txt");
        loader = new IODataLoader();
        var evaluator = new PartOneEvaluator();
        try {
            problem = new InvalidEntriesNorthPole(evaluator);
            assertEquals(1227775554L, problem.sumInvalidIds(loader.loadFromPath(path)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}