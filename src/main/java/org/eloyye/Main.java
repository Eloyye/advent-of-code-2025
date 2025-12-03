package org.eloyye;

import io.github.cdimascio.dotenv.Dotenv;
import org.eloyye.network.AdventOfCodeDataLoader;
import org.eloyye.network.IODataLoader;
import org.eloyye.problemset.day1.SecretEntrancePartTwo;
import org.eloyye.problemset.day2.InvalidEntriesNorthPole;
import org.eloyye.problemset.day2.PartTwoEvaluator;
import org.eloyye.problemset.day3.EmergencyBankProblem;
import org.eloyye.problemset.day3.EmergencyBankProblem2;

import java.io.IOException;
import java.net.HttpCookie;
import java.net.http.HttpClient;
import java.nio.file.Path;

public class Main {
    static void main() throws IOException {
        Dotenv dotenv = Dotenv.load();
        var cookieValue = dotenv.get("AOC_SESSION_COOKIE");
//        AdventOfCodeDataLoader loader = new AdventOfCodeDataLoader(HttpClient.newHttpClient(), new HttpCookie("session", cookieValue));
        var pathFile = Path.of("data/day2/dataset.txt");
        IODataLoader ioLoader = new IODataLoader();
        AdventOfCodeDataLoader aocLoader = new AdventOfCodeDataLoader(HttpClient.newHttpClient(), new HttpCookie("session", cookieValue));
//        var problem = new SecretEntrancePartTwo(aocLoader.streamLineFromYearAndDay(2025, 1));
//        var problem = new SecretEntrancePartTwo(ioLoader.loadFromPath(pathFile));
//        var problem = new InvalidEntriesNorthPole(new PartTwoEvaluator());
        var problem = new EmergencyBankProblem2();
        var result = problem.calculateTotalOutputJoltage(aocLoader.streamLineFromYearAndDay(2025, 3));
        System.out.println(result);
    }
}
