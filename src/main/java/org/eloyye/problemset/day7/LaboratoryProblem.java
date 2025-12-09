package org.eloyye.problemset.day7;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;

public class LaboratoryProblem {
    protected enum LabObject {
        START, EMPTY, SPLITTER;

        public static LabObject fromChar(char c) {
            return switch (c) {
                case 'S' -> START;
                case '.' -> EMPTY;
                case '^' -> SPLITTER;
                default -> throw new IllegalArgumentException("Invalid character for LabObject: " + c);
            };
        }
    }

    protected record LabObjectPosition(int row, int col, LabObject labObject){}
    protected record RawPosition(int row, int col){}

    public LaboratoryProblem() {
    }
    public long numSplits(final Stream<String> lines) {
//        2d grid representation
        final var grid = createGrid(lines);
        final var startingPosition = findStartingPosition(grid);
        final var queue = new LinkedList<LabObjectPosition>();
        final var visited = new HashSet<LabObjectPosition>();
        queue.add(startingPosition);
        visited.add(startingPosition);
        var numSplits = 0L;
        while (!queue.isEmpty()) {
            var currentPosition = queue.removeFirst();
            if (currentPosition.labObject == LabObject.SPLITTER) {
                numSplits++;
                LabObjectPosition leftPosition = new LabObjectPosition(currentPosition.row, currentPosition.col - 1, grid.get(currentPosition.row).get(currentPosition.col - 1));
                LabObjectPosition rightPosition = new LabObjectPosition(currentPosition.row, currentPosition.col + 1, grid.get(currentPosition.row).get(currentPosition.col + 1));
                if (leftPosition.col >= 0 && !visited.contains(leftPosition)) {
                    queue.add(leftPosition);
                    visited.add(leftPosition);
                }
                if (rightPosition.col < grid.get(currentPosition.row).size() && !visited.contains(rightPosition)) {
                    queue.add(rightPosition);
                    visited.add(rightPosition);
                }
                continue;
            }
            var bottomRow = currentPosition.row + 1;
            if (bottomRow >= grid.size()) {
                continue;
            }
//            bottomRow should be safe to access
            var bottomPosition = new LabObjectPosition(bottomRow, currentPosition.col, grid.get(bottomRow).get(currentPosition.col));
            if (!visited.contains(bottomPosition)) {
                queue.add(bottomPosition);
                visited.add(bottomPosition);
            }
        }
        return numSplits;
    }



    @NotNull
    private LabObjectPosition findStartingPosition(@NotNull final List<List<LabObject>> grid) {
        assert !grid.isEmpty();
        var ROWS = grid.size();
        var COLS = grid.getFirst().size();
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (grid.get(row).get(col) == LabObject.START) {
                    return new LabObjectPosition(row, col, grid.get(row).get(col));
                }
            }
        }
        assert false; // there should be atleast one starting position
        return null;
    }

    @NotNull
    private List<List<LabObject>> createGrid(final @NotNull Stream<String> lines) {
        final var grid = new ArrayList<List<LabObject>>();
        lines.forEachOrdered(line -> {
            final var row = new ArrayList<LabObject>();
            line.chars().forEachOrdered(c -> {
                row.add(LabObject.fromChar((char) c));
            });
            grid.add(row);
        });
        return grid;
    }

    public long numDifferentTimelines(Stream<String> streamLines) {
//        perform dfs
        final var grid = createGrid(streamLines);
        final var startingPosition = findStartingPosition(grid);
        final var dp = new long[grid.size()][grid.getFirst().size()];
        return pathSingleTimeline(new RawPosition(startingPosition.row, startingPosition.col), grid, dp);
    }

    private long pathSingleTimeline(RawPosition position, List<List<LabObject>> grid, long[][] dp) {
        var ROWS = grid.size();
        var COLS = grid.getFirst().size();
        if (position.col < 0 || position.col >= COLS) {
            return 0;
        }
        if (position.row < 0 || position.row >= ROWS) {
            return 1;
        }

        if (dp[position.row][position.col] != 0) {
            return dp[position.row][position.col];
        }

        if (grid.get(position.row).get(position.col) == LabObject.SPLITTER) {
            dp[position.row][position.col] = pathSingleTimeline(new RawPosition(position.row, position.col - 1), grid, dp)
            + pathSingleTimeline(new RawPosition(position.row, position.col + 1), grid, dp);
            return dp[position.row][position.col];
        }
        dp[position.row][position.col] = pathSingleTimeline(new RawPosition(position.row + 1, position.col), grid, dp);
        return dp[position.row][position.col];
    }


}
