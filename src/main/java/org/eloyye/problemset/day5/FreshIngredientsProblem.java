package org.eloyye.problemset.day5;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FreshIngredientsProblem {
    protected record Range(long min, long max) {
        @NotNull
        public static List<Range> collapseRanges(@NotNull final List<Range> ranges) {
//            sort ranges by min value
            ranges.sort(Comparator.comparingLong(r -> r.min));
            var result = new ArrayList<Range>();
            for (var range : ranges) {
                if (result.isEmpty() || result.getLast().max < range.min - 1) {
                    result.add(range);
                    continue;
                }
                result.set(result.size() - 1, new Range(result.getLast().min, Math.max(range.max, result.getLast().max)));
            }
            return result;
        }

        public boolean contains(Long value) {
            return value >= min && value <= max;
        }

    }

    protected record RangeQueries(List<Range> range, List<Long> queries){
        @NotNull
        public static RangeQueries of(@NotNull final Stream<String> lines) {
            final var ranges = new ArrayList<Range>();
            final var queries = new ArrayList<Long>();
            AtomicBoolean isQueryStageFlag = new AtomicBoolean(false);

            lines.forEachOrdered(line -> {
                // check empty line
                if (line.isBlank()) {
                    isQueryStageFlag.set(true);
                    return;
                }
                if (isQueryStageFlag.get()) {
                    queries.add(Long.parseLong(line));
                } else {
                    var parts = line.split("-");
                    assert parts.length == 2;
                    ranges.add(new Range(Long.parseLong(parts[0]), Long.parseLong(parts[1])));
                }

            });
            return new RangeQueries(ranges, queries);
        }
    }

    protected final TreeMap<Long, Range> ranges;
    protected final List<Long> queries;

    public FreshIngredientsProblem(@NotNull final Stream<String> lines) {
        final var rangeQueries = RangeQueries.of(lines);
        this.ranges = Range.collapseRanges(rangeQueries.range).stream().collect(Collectors.toMap(
                Range::min,
                range -> range,
                (existing, _) -> existing,
                TreeMap::new
        ));
        this.queries = rangeQueries.queries;
    }

    public long countFreshIngredients() {
        return this.queries.stream().reduce(0L, (accumulatorResult, query) -> {
            if (checkIfInRange(query)) {
                return accumulatorResult + 1;
            }
            return accumulatorResult;
        }, Long::sum);
    }

    public long countFreshIngredientsTotal() {
        return this.ranges.values().stream().mapToLong(range -> range.max - range.min + 1).sum();
    }

    private boolean checkIfInRange(@NotNull final Long query) {
        var guessKey = this.ranges.floorKey(query);
        if (guessKey == null) {
            return false;
        }
        var guessRange = this.ranges.get(guessKey);
        return guessRange.contains(query);
    }

}
