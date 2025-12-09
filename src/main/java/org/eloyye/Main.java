package org.eloyye;

import io.github.cdimascio.dotenv.Dotenv;
import org.eloyye.network.AdventOfCodeDataLoader;
import org.eloyye.network.IODataLoader;
import org.eloyye.problemset.day1.SecretEntrancePartTwo;
import org.eloyye.problemset.day2.InvalidEntriesNorthPole;
import org.eloyye.problemset.day2.PartTwoEvaluator;
import org.eloyye.problemset.day3.EmergencyBankProblem;
import org.eloyye.problemset.day3.EmergencyBankProblem2;
import org.eloyye.problemset.day4.RollsAccessibleProblem;
import org.eloyye.problemset.day5.FreshIngredientsProblem;
import org.eloyye.problemset.day6.TrashCompactorProblem;
import org.eloyye.problemset.day7.LaboratoryProblem;
import org.eloyye.problemset.day8.PlaygroundProblem;

import java.io.IOException;
import java.net.HttpCookie;
import java.net.http.HttpClient;
import java.nio.file.Path;

public class Main {
    static void main() throws IOException {
        Dotenv dotenv = Dotenv.load();
        final var cookieValue = dotenv.get("AOC_SESSION_COOKIE");
//        AdventOfCodeDataLoader loader = new AdventOfCodeDataLoader(HttpClient.newHttpClient(), new HttpCookie("session", cookieValue));
        final var pathFile = Path.of("data/day2/dataset.txt");
        final IODataLoader ioLoader = new IODataLoader();
        final AdventOfCodeDataLoader aocLoader = new AdventOfCodeDataLoader(HttpClient.newHttpClient(), new HttpCookie("session", cookieValue));
//        var problem = new SecretEntrancePartTwo(aocLoader.streamLineFromYearAndDay(2025, 1));
//        var problem = new SecretEntrancePartTwo(ioLoader.loadFromPath(pathFile));
//        var problem = new InvalidEntriesNorthPole(new PartTwoEvaluator());
//        final var problem = new EmergencyBankProblem2();
//        final var problem = new RollsAccessibleProblem(aocLoader.streamLineFromYearAndDay(2025, 4));
//        final var problem = new FreshIngredientsProblem(aocLoader.streamLineFromYearAndDay(2025, 5));
//        final var result = problem.countFreshIngredientsTotal();
//        final var result = new TrashCompactorProblem().calculateGrandTotalSumColumnwise(aocLoader.streamLineFromYearAndDay(2025, 6));
//        final var result = new LaboratoryProblem().numDifferentTimelines(aocLoader.streamLineFromYearAndDay(2025, 7));
//        final var result = new PlaygroundProblem().productOfSizeLargestCircuits(aocLoader.streamLineFromYearAndDay(2025, 8), 1000);
        final var result = new PlaygroundProblem().findProductOfLastTwoJB(aocLoader.streamLineFromYearAndDay(2025, 8));
        System.out.println(result);
    }
}
