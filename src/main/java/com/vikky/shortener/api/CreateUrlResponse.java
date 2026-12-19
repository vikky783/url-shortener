package com.vikky.shortener.api;

public record CreateUrlResponse(String code, String shortUrl, String longUrl) {
}
