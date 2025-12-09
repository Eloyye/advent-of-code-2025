package org.eloyye.problemset.day4;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class RollsAccessibleProblem {
    protected final List<List<Character>> grid;
    protected final int rowCount;
    protected final int colCount;
    static final List<List<Integer>> adjacentDirections = getAdjChangeDirections();


    public RollsAccessibleProblem(final Stream<String> lines) {
        this.grid = fromStreamCreateGrid(lines);
        this.rowCount = grid.size();
        this.colCount = grid.getFirst().size();
    }

    /**
     * Calculate the number of rolls accessible from the given lines.
     * - Rolls are accessible if a roll of paper contains less than 4 adjacent rolls.
     * - `@` denotes a roll of paper.
     * - `.` denotes an empty space.
     * - `x` denotes marked for removal and is row accessible.
     *
     * @return the number of rolls accessible by forklift.
     */
    public int rollsAccessible() {
        assert !grid.isEmpty();
        var numRollsAccessible = 0;
        for (var row = 0; row < rowCount; row++) {
            for (var col = 0; col < colCount; col++) {
                if (isRollPaperAccessible(grid, row, col)) {
                    numRollsAccessible++;
                }
            }
        }
        return numRollsAccessible;
    }

    public int removeAccessibleRollsUntilNoMoreAccessible() {
        var result = 0;
        var numAccessibleRemoved = 0;
        do {
            numAccessibleRemoved = singlePassRemoval();
            result += numAccessibleRemoved;
        } while (numAccessibleRemoved > 0); // if no rolls are removed in this pass, then next next input will be the same, thus exit.
        return result;
    }

    public int singlePassRemoval() {
        var countRemovals = 0;
        //        mutates grid
        for (var row = 0; row < rowCount; row++) {
            for (var col = 0; col < colCount; col++) {
                if (isRollPaperAccessible(grid, row, col)) {
//                    stage for removal
                    grid.get(row).set(col, 'x');
                    countRemovals++;
                }
            }
        }

//        mark all `x` for deletion
        for (var row = 0; row < rowCount; row++) {
            for (var col = 0; col < colCount; col++) {
                if (grid.get(row).get(col) == 'x') {
                    grid.get(row).set(col, '.');
                }
            }
        }

        return countRemovals;
    }

    //
    // HELPER METHODS
    //

    protected List<List<Character>> fromStreamCreateGrid(final Stream<String> lines) {
        final var result = new ArrayList<List<Character>>();
        lines.forEachOrdered(elem -> {
            result.add(new ArrayList<>(elem.chars().mapToObj(c -> (char) c).toList()));
        });
        return result;
    }

    protected boolean isRollPaperAccessible(final List<List<Character>> grid, final int row, final int col) {
        if (grid.get(row).get(col) != '@') {
//            not a roll of paper
            return false;
        }
        var adjacentRollsCount = 0;
        for (var adjDirection : adjacentDirections) {
            final var finalRow = row + adjDirection.get(0);
            final var finalCol = col + adjDirection.get(1);
            if (
                    finalRow < 0 ||
                    finalRow >= rowCount ||
                    finalCol < 0 ||
                    finalCol >= colCount ||
                    grid.get(finalRow).get(finalCol) == '.'
            ) {
                continue;
            }
            assert grid.get(finalRow).get(finalCol) == '@' || grid.get(finalRow).get(finalCol) == 'x';
            adjacentRollsCount++;
        }
        return adjacentRollsCount < 4;
    }

    protected static List<List<Integer>> getAdjChangeDirections() {
        final var result = new ArrayList<List<Integer>>();
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                result.add(List.of(i, j));
            }
        }
        return result;
    }
}
