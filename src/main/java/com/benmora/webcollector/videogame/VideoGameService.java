package com.benmora.webcollector.videogame;
import java.util.List;

import org.springframework.stereotype.Component;

import com.benmora.webcollector.videogame.steamapi.SteamApiService;
import com.benmora.webcollector.videogame.steamapi.SteamGame;

import java.util.ArrayList;

@Component
public class VideoGameService {
    private final SteamApiService steamApi;

    public VideoGameService(SteamApiService steamApi) {
        this.steamApi = steamApi;
    }

    private void collectVideoGames() {

        List<SteamGame> steamOwnedGames = steamApi.getOwnedGames();

        for (SteamGame steamGame : steamOwnedGames) {
      
            VideoGame vg = new VideoGame();
            vg.setTitle(steamApi.getGameTitle(steamGame.appId()));

            //videoGame.setTitle(getTitleFromSteamGame(steamGame.getAppId()));
            //videoGame.setTimeConsumed(Long.parseLong(steamGame.getRtimeLastPlayed()));

            //videoGameRepository.save(videoGame);
        }

    }

    private void collectVideoGameThumbnails() {

    }

    public void collect() {
        //collect owned games

        collectVideoGames();

        //collect game names

        //collect game thumbnails

        //1. get recent games from Steam API
        getMyRecentGames();

        //2. Insert list into the database
    }

    public List<VideoGame> getMyRecentGames() {

        //GET Owned games from Steam API

        //Update the DB with new information
        String response = steamApi.getMyRecentGames();
        // Parse the response and convert it to a list of VideoGame objects
        // For simplicity, returning an empty list here
        return new ArrayList<>();
    }


}
