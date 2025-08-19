package com.literalura.literalura.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GutendexService {

    private static final String API_URL = "https://gutendex.com/books/";

    public String searchBookByTitle(String title) {
        RestTemplate restTemplate = new RestTemplate();
        String url = API_URL + "?search=" + title.replace(" ", "+");
        return restTemplate.getForObject(url, String.class);
    }
}


