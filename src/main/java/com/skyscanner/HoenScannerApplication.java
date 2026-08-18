package com.skyscanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public String getName() {
        return "hoen-scanner";
    }

    @Override
    public void initialize(final Bootstrap<HoenScannerConfiguration> bootstrap) {
    }

    @Override
    public void run(final HoenScannerConfiguration configuration,
                    final Environment environment) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        InputStream carsFile = getClass()
                .getClassLoader()
                .getResourceAsStream("rental_cars.json");

        InputStream hotelsFile = getClass()
                .getClassLoader()
                .getResourceAsStream("hotels.json");

        List<SearchResult> results = new ArrayList<>();

        List<SearchResult> cars = mapper.readValue(
                carsFile,
                new TypeReference<List<SearchResult>>() {}
        );

        for (SearchResult result : cars) {
            result.setKind("car");
            results.add(result);
        }

        List<SearchResult> hotels = mapper.readValue(
                hotelsFile,
                new TypeReference<List<SearchResult>>() {}
        );

        for (SearchResult result : hotels) {
            result.setKind("hotel");
            results.add(result);
        }

        environment.jersey().register(new SearchResource(results));
    }
}