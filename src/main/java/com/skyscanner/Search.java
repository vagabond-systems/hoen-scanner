package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonProperty;

// this is a search request object that will be sent to the /search endpoint
public class Search {

    @JsonProperty
    private String city;

    public Search() {
    }

    public Search(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
}
