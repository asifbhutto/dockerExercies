package com.test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class WebPing {

	public static void main(String[] args) {

		String target = System.getenv().getOrDefault("TARGET", "blog.sixeyed.com");
		String method = System.getenv().getOrDefault("METHOD", "HEAD");
		int interval = Integer.parseInt(System.getenv().getOrDefault("INTERVAL", "3000"));

		System.out.printf("** web-ping ** Pinging: %s; method: %s; %dms intervals%n", target, method, interval);

		HttpClient client = HttpClient.newHttpClient();
		AtomicInteger counter = new AtomicInteger(1);

		var scheduler = Executors.newSingleThreadScheduledExecutor();

		scheduler.scheduleAtFixedRate(() -> {

			long start = System.currentTimeMillis();

			System.out.printf("Making request number: %d; at %d%n", counter.getAndIncrement(), start);

			HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://" + target))
					.method(method, HttpRequest.BodyPublishers.noBody()).timeout(Duration.ofMillis(interval)).build();

			client.sendAsync(request, HttpResponse.BodyHandlers.discarding()).thenAccept(res -> {
				long end = System.currentTimeMillis();
				System.out.printf("Got response status: %d at %d; duration: %dms%n", res.statusCode(), end,
						end - start);
			}).exceptionally(e -> {
				System.err.println("Error: " + e.getMessage());
				return null;
			});

		}, 0, interval, TimeUnit.MILLISECONDS);

		Runtime.getRuntime().addShutdownHook(new Thread(scheduler::shutdown));
	}
}
