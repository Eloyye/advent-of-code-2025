package org.eloyye.problemset.day3;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.stream.Stream;

public class EmergencyBankProblem2 extends EmergencyBankProblem {
    @Override
    public long calculateTotalOutputJoltage(@NotNull final Stream<String> lines) {
        return lines.reduce(0L, (acc, line) -> {
            final var digits = parseLine(line);
            Deque<Integer> stack = new ArrayDeque<>();
            for (int i = 0; i < digits.size(); i++) {
                int digit = digits.get(i);
                int remaining = digits.size() - 1 - i;

//                is current digit greater than the number at top of the stack? and can we pop the remaining digits to ensure total of 12 digits?
                while (!stack.isEmpty() && digit > stack.peekLast() && (stack.size() + remaining >= 12)) {
                    stack.pollLast();
                }

                if (stack.size() < 12) {
                    stack.offerLast(digit);
                }
            }
            var maxJoltage = listToNum(stack);
            return acc + maxJoltage;
        }, Long::sum);

    }

    private long listToNum(final Deque<Integer> stack) {
        long i = 0L;
        var result = 0L;
        for (var digit: stack.reversed()) {
            result += digit.longValue() * Double.valueOf(Math.pow(10L, i)).longValue();
            i++;
        }
        return result;
    }
}
