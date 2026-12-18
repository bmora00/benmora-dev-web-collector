package com.benmora.webcollector.videogame.steamapi;
import com.fasterxml.jackson.annotation.JsonProperty;
public record SteamGame(

    @JsonProperty("appid")
    String appId,
    @JsonProperty("rtime_last_played")
    String rtimeLastPlayed
    
) {}

