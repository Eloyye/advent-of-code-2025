package org.eloyye.problemset.day8;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PlaygroundProblemTest {

    private PlaygroundProblem problem;
    private Stream<String> loader;

    @BeforeEach
    void setUp() throws IOException {
        var path = Path.of("data/day8/example");
        loader = new IODataLoader().loadFromPath(path);
        problem = new PlaygroundProblem();
    }

    @Test
    void productOfSizeLargestCircuits() {
        var result = problem.productOfSizeLargestCircuits(loader, 10);
        var expected = 40L;
        assertEquals(expected, result);
    }

    @Test
    void testDirectedEdge() {
        var from = new PlaygroundProblem.JunctionBox(0, 0, 0);
        var to = new PlaygroundProblem.JunctionBox(1, 1, 1);
        var edge = new PlaygroundProblem.UndirectedEdge(from, to);
        var otherEdge= new PlaygroundProblem.UndirectedEdge(to, from);
        assertEquals(edge, otherEdge);
    }

    @Test
    void part2() {
        var result = problem.findProductOfLastTwoJB(loader);
        var expected = 25272;
        assertEquals(expected, result);
    }
}