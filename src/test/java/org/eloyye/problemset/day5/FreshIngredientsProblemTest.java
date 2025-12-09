package org.eloyye.problemset.day5;

import org.eloyye.network.IODataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FreshIngredientsProblemTest {

    private FreshIngredientsProblem problem;

    @BeforeEach
    void setUp() throws IOException {
        final var loader = new IODataLoader();
        final var exampleLoader = loader.loadFromPath(Path.of("data/day5/example"));
        problem = new FreshIngredientsProblem(exampleLoader);
    }

    @Test
    void countFreshIngredients() {
        var result = problem.countFreshIngredients();
        var expected = 3;
        assertEquals(expected, result);
    }

    @Test
    void countFreshIngredientsTotal() {
        var result = problem.countFreshIngredientsTotal();
        var expected = 14;
        assertEquals(expected, result);
    }
}