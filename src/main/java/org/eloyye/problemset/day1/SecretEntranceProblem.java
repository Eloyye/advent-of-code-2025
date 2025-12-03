package org.eloyye.problemset.day1;

import java.util.stream.Stream;

public class SecretEntranceProblem {
    protected enum Direction {
        LEFT, RIGHT
    }

    protected record StepAndNumZeroes(int steps, int numZeroes){}

    protected final Stream<String> loader;

    public SecretEntranceProblem(Stream<String> loader) {
        this.loader = loader;
    }

    protected int rotate(int initialPosition, int steps, Direction direction, int MOD) {
        return Math.floorMod((initialPosition + (direction == Direction.LEFT ? -steps : steps)), MOD);
    }

    public int solvePassword() {
        var initialPosition = 50;
        var MOD = 100;
        // Remove unused variable 'something'

        // Store the result of the reduction (which is a StepAndNumZeroes object)
        StepAndNumZeroes finalState = this.loader.reduce(
                new StepAndNumZeroes(initialPosition, 0),
                (obj, line) -> {
                    var rotation = line.charAt(0) == 'L' ? Direction.LEFT : Direction.RIGHT;
                    int numOfSteps = Integer.parseInt(line.substring(1));

                    var result = rotate(obj.steps(), numOfSteps, rotation, MOD);

                    int newZeroes = result == 0 ? obj.numZeroes() + 1 : obj.numZeroes();

                    return new StepAndNumZeroes(result, newZeroes);
                },
                (pos1, pos2) -> pos2);

        // Return the specific integer property required (assuming 'steps' is the password)
        return finalState.numZeroes();
    }

}
