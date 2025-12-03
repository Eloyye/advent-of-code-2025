package org.eloyye.problemset.day2;

public class PartTwoEvaluator implements InvalidIdEvaluator{
    private boolean isInvalid(long id) {
        final var stringId = String.valueOf(id);
        for (var end = 1; end < stringId.length(); end++) {
            final var referenceSubstring = stringId.substring(0, end);
            var isInvalidFlag = true;
            for (var start = end; start < stringId.length(); start += referenceSubstring.length()) {
                if (start + referenceSubstring.length() > stringId.length()) {
                    isInvalidFlag = false;
                    continue;
                }
                final var next = stringId.substring(start, start + referenceSubstring.length());
                if (!referenceSubstring.equals(next)) {
                    isInvalidFlag = false;
                    break;
                }
            }
            if (isInvalidFlag) {
                return true;
            }
        }
        return false;
    }

    @Override
    public long sumAllInvalidNumbers(IdInterval interval) {
        var result = 0L;
        for (long i = interval.min(); i <= interval.max(); i++) {
            if (!isInvalid(i)) {
                continue;
            }
            result += i;
        }
        return result;
    }
}
