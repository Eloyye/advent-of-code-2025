package org.eloyye.problemset.day6;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class TrashCompactorProblem {
    protected enum Operator {
        ADD, MULTIPLY
    }

    protected class Expression {
        protected static class EvaluationException extends RuntimeException {}

        private final List<Long> terms;
        private Operator operator;

        public Expression() {
            this.terms = new ArrayList<>();
            this.operator = null;
        }

        public Expression(List<Long> terms, Operator operator) {
            this.terms = terms;
            this.operator = operator;
        }

        public void setOperator(Operator operator) {
            this.operator = operator;
        }

        public void addTerm(long term) {
            terms.add(term);
        }

        public long evaluate() {
            return switch (this.operator) {
                case ADD -> terms.stream().mapToLong(Long::longValue).sum();
                case MULTIPLY -> terms.stream().reduce(1L, (accumulator, term) -> accumulator * term);
                case null -> throw new EvaluationException();
            };
        }
    }

    protected final List<Expression> expressions;
    public static final Pattern pattern = Pattern.compile("\\d+|[+*]");


    public TrashCompactorProblem() {
        this.expressions = new ArrayList<>();
    }

    private boolean isOperator(String term) {
        return term.equals("+") || term.equals("*");
    }

    private Operator toOperator(String term) {
        return switch (term) {
            case "+" -> Operator.ADD;
            case "*" -> Operator.MULTIPLY;
            default -> null;
        };
    }

    public long calculateGrandTotalSum(Stream<String> lines) {
        lines.forEach(line -> {
            //            split line by whitespace
            final var tokens = pattern.matcher(line).results().map(MatchResult::group).toList();
            assert !tokens.isEmpty();

            var lineAreAllOperators = isOperator(tokens.getFirst());

            if (this.expressions.isEmpty()) {
                for (var token: tokens) {
                    var expression = new Expression();
                    if (lineAreAllOperators) {
                        expression.setOperator(toOperator(token));
                    } else {
//                        numbers
                        expression.addTerm(Long.parseLong(token));
                    }
                    this.expressions.add(expression);
                }
            } else {
                for (var i = 0; i < tokens.size(); i++) {
                    var token = tokens.get(i);
                    if (lineAreAllOperators) {
                        this.expressions.get(i).setOperator(toOperator(token));
                    } else {
                        this.expressions.get(i).addTerm(Long.parseLong(token));
                    }
                }
            }
        });
        return evaluateFinalExpressions();
    }

    public long calculateGrandTotalSumColumnwise(@NotNull Stream<String> stringStream) {
//      convert strings of characters into tabular format
        final var matrix = toMatrix(stringStream);
        final var numCols = matrix.getFirst().size();
        //      for each column convert to number starting from top to bottom (lsd to msd)
//        update this.expressions
        var currentExpression = new Expression();
        for (var col = numCols - 1; -1 < col; col--) {
            var digitBuilder = new StringBuilder();
            Operator operator = null;
            for (var row : matrix) {
//                number or an operator
                final var token = row.get(col);
                if (!isOperator(token) && !token.equals(" ") && !token.isEmpty()) {
                    digitBuilder.append(token);
                }
                if (isOperator(token)) {
                    operator = toOperator(token);
                    break;
                }
            }
            String resultingString = digitBuilder.toString();
            if (resultingString.isEmpty() || resultingString.isBlank()) {
                continue;
            }

            var value = Long.parseLong(resultingString);
            currentExpression.addTerm(value);
            if (operator != null) {
                currentExpression.setOperator(operator);
                this.expressions.add(currentExpression);
                currentExpression = new Expression();
            }
        }
        return evaluateFinalExpressions();
    }

    private long evaluateFinalExpressions() {
        return this.expressions.stream().mapToLong(Expression::evaluate).sum();
    }

    @NotNull
    private List<List<String>> toMatrix(@NotNull final Stream<String> stringStream) {
        final var result = new ArrayList<List<String>>();
        stringStream.forEach(line -> {
            var row = new ArrayList<String>();
            for (var charac: line.toCharArray()) {
                String c = String.valueOf(charac);
                row.add(c);
            }

            result.add(row);
        });

        int maxWidth = result.stream().mapToInt(List::size).max().orElse(0);
        for (var row : result) {
            while (row.size() < maxWidth) {
                row.add(" ");
            }
        }

        return result;
    }

    private void debugPrint(@NotNull List<List<String>> list) {
        for (var row : list) {
            System.out.println(row.size());
        }
    }

    private void printAsTable(List<List<String>> list) {
        for (var row : list) {
            for (var item : row) {
                // %-15s means: "String, left-aligned, 15 characters wide"
                System.out.printf("%-15s", item);
            }
            System.out.println(); // Newline after each row
        }
    }

}
