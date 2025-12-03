package org.eloyye.problemset.day2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class InvalidEntriesNorthPole {
    protected class EntryParser {
        protected static class EntryParserException extends RuntimeException {}

        public List<IdInterval> parse(String line) {

            var stringIntervals = line.split(",");
            var intervals = new ArrayList<IdInterval>();
            for (var interval : stringIntervals) {
                var parts = interval.split("-");
                if (parts.length != 2) {
                    throw new EntryParserException();
                }
                var min = Long.parseLong(parts[0]);
                var max = Long.parseLong(parts[1]);
                assert 0 <= min && min <= max;
                intervals.add(new IdInterval(min, max));
            }
            return intervals;
        }
    }

    protected final InvalidIdEvaluator evaluator;

    public InvalidEntriesNorthPole(InvalidIdEvaluator evaluator) {
        this.evaluator = evaluator;
    }

    /**
     * Given a stream of strings representing range of ids separated by commas, return the sum of all invalid ids.
     *
     * @param loader Stream of strings representing a range of ids separated by commas.
     * @return The sum of all invalid ids.
     */
    public Long sumInvalidIds(Stream<String> loader) {
        var parser = new EntryParser();
        return loader.reduce(0L, (sum, line) -> {
            var intervals = parser.parse(line);
            return sum + intervals.stream().mapToLong(evaluator::sumAllInvalidNumbers).sum();
        }, Long::sum);
    }
}
