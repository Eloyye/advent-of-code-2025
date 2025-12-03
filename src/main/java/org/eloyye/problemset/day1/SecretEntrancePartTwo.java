package org.eloyye.problemset.day1;

import java.util.stream.Stream;

import static java.lang.Math.abs;

public class SecretEntrancePartTwo extends SecretEntranceProblem {
    public SecretEntrancePartTwo(Stream<String> loader) {
        super(loader);
    }

    @Override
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

                    var numTimesPassedThroughZero = countNumberTimesPassingThroughZero(obj.steps(), numOfSteps, rotation, MOD);

                    return new StepAndNumZeroes(result, obj.numZeroes() + numTimesPassedThroughZero);
                },
                (pos1, pos2) -> pos2);

        // Return the specific integer property required (assuming 'steps' is the password)
        return finalState.numZeroes();
    }

    private int countNumberTimesPassingThroughZero(int initialStep, int numOfSteps, Direction direction, int MOD) {
        var stepsApplied = (direction == Direction.LEFT ? -numOfSteps : numOfSteps);
//        either
        var stepsToZero = (direction == Direction.LEFT ? initialStep : MOD - initialStep);

        stepsToZero = stepsToZero == 0 ? MOD : stepsToZero;

        if (abs(stepsApplied) < abs(stepsToZero)) {
            return 0;
        }

        var stepsToZeroSigned = (direction == Direction.LEFT ? stepsToZero : -stepsToZero);

        int result = Math.floorDiv(abs(stepsApplied + stepsToZeroSigned), MOD) + 1;
        return result;

    }
}
