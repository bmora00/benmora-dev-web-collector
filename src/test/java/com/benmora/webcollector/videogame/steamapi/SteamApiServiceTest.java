package com.benmora.webcollector.videogame.steamapi;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class SteamApiServiceTest {
    
    @Test
    public void testGetOwnedGames() {
        SteamApiService service = new SteamApiService();
        ArrayList<SteamGame> games = service.getOwnedGames();
        assertNotNull(games);
    }
}
    