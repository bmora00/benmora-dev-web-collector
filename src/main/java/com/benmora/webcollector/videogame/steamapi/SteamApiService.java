package com.benmora.webcollector.videogame.steamapi;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.util.MultiValueMap;
import org.springframework.util.LinkedMultiValueMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;

@Component
public class SteamApiService {
    private static final Logger logger = LoggerFactory.getLogger(SteamApiService.class);
    
    public SteamApiService() {
    }

    @Value("${steam.api.key}")
    private String apiKey;

    @Value("${steam.api.url}")
    private String apiUrl;

    @Value("${steam.user}")
    private String steamUser;


    public ArrayList<SteamGame> getOwnedGames() {

        URI uri = UriComponentsBuilder.fromUriString(apiUrl + "/IPlayerService/GetOwnedGames/v0001")
                .queryParam("steamid", steamUser)
                .queryParam("key", apiKey)
                .build()
                .toUri();

        // HttpHeaders headers = new HttpHeaders();
        // headers.set("Authorization", "Bearer " + apiKey);

        logger.info("Sending request to Steam API: {}", uri);
        //logger.info("Request headers: {}", headers);
        //logger.info("Request parameters: {}", params);

        ResponseEntity<GetOwnedGamesResponse> response = new RestTemplate().exchange(uri, HttpMethod.GET, null, GetOwnedGamesResponse.class);

        logger.info("Received response from Steam API: {}", response.getBody());
        return new ArrayList<>(response.getBody().response().games());

    }

    public String getGameTitle(String appId) {

        URI uri = UriComponentsBuilder.fromUriString(apiUrl + "/ISteamUserStats/GetSchemaForGame/v0001")
                .queryParam("appid", appId)
                .queryParam("key", apiKey)
                .build()
                .toUri();

        ResponseEntity<GetSchemaForGameResponse> response = new RestTemplate().exchange(uri, HttpMethod.GET, null, GetSchemaForGameResponse.class);
        logger.info("Received response from Steam API: {}", response.getBody());
        return response.getBody().game().gameName();

    }



    public String getMyRecentGames() {

        //GET list of games owned (GetOwnedGames)

        //iterate through the list of games and find 
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("steamid", steamUser);
        params.add("key", apiKey);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(params, headers);

        RestTemplate restTemplate = new RestTemplate();
        String url = apiUrl + "/ISteamUser/GetPlayerSummaries/v0002";
        logger.info("Sending request to Steam API: {}", url);
        logger.info("ApiKey: {}", apiKey);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

        logger.info("Response from Steam API: {}", response.getBody());
        return response.getBody();

    }


}
