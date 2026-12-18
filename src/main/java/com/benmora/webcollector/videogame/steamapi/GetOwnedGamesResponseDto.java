package com.benmora.webcollector.videogame.steamapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record GetOwnedGamesResponseDto (
    
    @JsonProperty("game_count")
    Integer gameCount,
    List<SteamGame> games
    
){
    
}
