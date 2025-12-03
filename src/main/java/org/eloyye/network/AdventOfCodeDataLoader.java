package org.eloyye.network;

import java.io.IOException;
import java.net.HttpCookie;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.stream.Stream;

public class AdventOfCodeDataLoader {
    private final HttpClient client;
    private final HttpCookie sessionCookie;

    public AdventOfCodeDataLoader(HttpClient client, HttpCookie sessionCookie) {
        this.client = client;
        this.sessionCookie = sessionCookie;
    }

    public Stream<String> streamLineFromYearAndDay(int year, int day) {
        var urlString = String.format("https://adventofcode.com/%d/day/%d/input", year, day);
        var request = HttpRequest
                .newBuilder()
                .uri(URI.create(urlString))
                .header("Cookie", "%s=%s".formatted(sessionCookie.getName(), sessionCookie.getValue()))
                .GET().build();
        try {
            var response = client.send(request, HttpResponse.BodyHandlers.ofLines());
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body().flatMap(line -> Arrays.stream(line.split("\\n")));
            } else {
                throw new RuntimeException("Failed to load data from %s; status code: %d".formatted(urlString, response.statusCode()));
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
