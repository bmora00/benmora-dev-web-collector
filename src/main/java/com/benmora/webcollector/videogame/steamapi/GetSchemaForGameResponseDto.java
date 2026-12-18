package com.benmora.webcollector.videogame.steamapi;

public record GetSchemaForGameResponseDto(
    String gameName,
    String gameVersion
) {
}
