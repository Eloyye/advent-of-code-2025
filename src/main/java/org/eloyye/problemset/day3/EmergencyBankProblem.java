package org.eloyye.problemset.day3;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Solves problem described in <a href="https://adventofcode.com/2025/day/3">...</a>
 */
public class EmergencyBankProblem {


    /**
     * Calculates the total output joltage based on stream of banks.
     * Example: 123456\n designates a bank.
     * Each bank contains digits 1-9.
     * We want the largest possible output joltage from each bank and take the sum.
     *
     * @param lines Stream of strings containing the voltage specifications. Each line represents a bank.
     * @return The total output joltage calculated from the specifications
     */
    public long calculateTotalOutputJoltage(@NotNull Stream<String> lines) {
//        stack of size two that is monotonically decreasing
        return lines.reduce(0L, (acc, line) -> {
            final var digits = parseLine(line);
            final var stack = new long[2];
            var maxJoltage = -100L; // any negative number will do as this value is expected to be updated
            for (var digit: digits) {
                if (stack[0] == 0) {
                    stack[0] = digit;
                    continue;
                }
                if (stack[1] == 0 || digit > stack[1]) {
                    stack[1] = digit;
                    maxJoltage = updateMaxVoltage(stack[0], digit, maxJoltage);
                    if (stack[0] < stack[1]) { // expect msd to be on left
                        stack[0] = stack[1];
                        stack[1] = 0;
                    }
//                    continue;
                }
            }
            assert maxJoltage > 0;
            return acc + maxJoltage;
        }, Long::sum);
    }

    protected long updateMaxVoltage(long msd, long lsd, long maxVoltage) {
        var num = msd * 10 + lsd;
        return Math.max(maxVoltage, num);
    }

    protected List<Integer> parseLine(String line) {
        return line.chars()
                .map(Character::getNumericValue)
                .boxed()
                .collect(Collectors.toList());
    }
}
