package org.eloyye.problemset.day2;

public class PartOneEvaluator implements InvalidIdEvaluator {
    private boolean isInvalid(long id) {
        var idString = String.valueOf(id);
        if (idString.length() % 2 != 0) { // odd length means that there are no repeating numbers
            return false;
        }
        // slice the string into two equally size pieces
        var firstHalf = idString.substring(0, idString.length() / 2);
        var secondHalf = idString.substring(idString.length() / 2);
        return firstHalf.equals(secondHalf);
    }

    @Override
    public long sumAllInvalidNumbers(IdInterval interval) {
        long min = interval.min();
        long max = interval.max();
        long result = 0;
        for (long i = min; i <= max; i++) {
            if (!isInvalid(i)) { // valid number
                continue;
            }
            result += i; // invalid number
        }
        return result;
    }
}
