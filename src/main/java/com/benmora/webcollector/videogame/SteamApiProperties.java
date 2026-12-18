package com.benmora.webcollector.videogame;

import java.util.Properties;

public class SteamApiProperties {
    
    private static Properties prop;

    public SteamApiProperties() {
        prop = new Properties();

        try {
            prop.load(getClass().getClassLoader().getResourceAsStream("steamapi.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Properties getProperties() {
        return prop;
    }
}


